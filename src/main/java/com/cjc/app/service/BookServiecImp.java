package com.cjc.app.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.cjc.app.entity.Book;
import com.cjc.app.repository.BookRepository;

@Service
public class BookServiecImp implements BookService {
	@Autowired
	private BookRepository br;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public List<Book> getAllData() {
		List<Book> list=br.findAll();
		return list;
	}

	@Override
	public Book saveData(Book b) {
		Book book=br.save(b);
		return book;
	}

	@Override
	public String deletData(int id) {
		String msg=null;
		if(br.existsById(id))
		{
			br.deleteById(id);
			msg="record is deleted   "+id;
			return msg;
		}
		msg="record is Not deleted   "+id;
		return msg;

	}

	@Override
	public Book updateData(int id, Book b) {

		if(br.existsById(id)) {
			b.setBid(id);
			Book book =br.save(b);
			return book;
		}
		return null;
	}

	@Override
	public Book partiallyUpdateData(int id, Book b) {

		if(br.existsById(id)) {
			
			Book dbBook=br.findById(id).get();

			modelMapper.map(b,dbBook);

			//yane aplyala multiple fild sathi as karav lagel mhanun model mapper used karto only 2 object map karun te houn jate update not need to write whole code
			//			if(b.getBname()!= null) {
			//				dbBook.setBname(b.getBname());
			//			}
			//			if(b.getPrice()!=null)
			//			{
			//				dbBook.setPrice(b.getPrice());
			//			}

			Book editProduct=br.save(dbBook);
			return editProduct;
		}
		return null;

	}

	@Override
	public List<Book> getProductByPage(int pageNumber, int size) {
		PageRequest pageRequest = PageRequest.of(pageNumber, size);
		Page<Book> page=br.findAll(pageRequest);
		List<Book> books =page.getContent();
		
		return books;
	}

	@Override
	public List<Book> getBookBySort(String sortby) {
	
		List<Book> book=null;
		
		if(sortby.equals("price_asc")) {
			Sort sort=Sort.by("price");
			// automatocallly set assending so not set any enum in sort method
			 book=br.findAll(sort);
    
		}
		if(sortby.equals("price_desc")) {
			Sort sort=Sort.by(Direction.DESC ,"price");
			// automatocallly set nahi hot mhanun ithe enum ghetala desending sathi
			//import org.springframework.data.domain.Sort;  for sorting used
			
			book=br.findAll(sort);
    
		}
		return book;
	
	}

}
