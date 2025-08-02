package com.cjc.app.service;

import java.util.List;

import com.cjc.app.entity.Book;

public interface BookService{

	List<Book> getAllData();
	Book saveData(Book b);
	String deletData(int id);
	Book updateData(int id ,Book b);
	Book partiallyUpdateData(int id,Book b);
	List<Book> getProductByPage(int pageNumber,int size);
   List<Book> getBookBySort(String sortby);



}
