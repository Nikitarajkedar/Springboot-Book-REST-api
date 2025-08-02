package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.entity.Book;
import com.cjc.app.service.BookService;


@RestController
public class BookController {
@Autowired
BookService bs;

//GET URL : http://localhost:9090/books

	@GetMapping(value = "/books")
	public ResponseEntity<List<Book>> getAllData(){

		List<Book> list=bs.getAllData();
		return new ResponseEntity<List<Book>>(list,HttpStatus.OK);

	}
//POST URL : http://localhost:9090/books
	@PostMapping(value = "/books")
	public ResponseEntity<Book> saveData(@RequestBody Book b){
		
		Book book=bs.saveData(b);
		return new ResponseEntity<Book>(book,HttpStatus.CREATED);
	}
	
	
	
//DETET URL : http://localhost:9090/books/1	
@DeleteMapping(value = "/books/{id}")
public ResponseEntity<String> detiteData(@PathVariable int id){
	
	String msg=bs.deletData(id);

		return new ResponseEntity<String>(msg,HttpStatus.OK);
}



//Put URL :  http://localhost:9090/books/1	
@PutMapping(value = "books/{id}")
public ResponseEntity<Book> updateData(@PathVariable int id ,@RequestBody Book b){
	
	Book book=bs.updateData(id, b);
			if(book!=null) {
				return new ResponseEntity<Book>(book,HttpStatus.OK); 
			}
	return new ResponseEntity<Book>(book,HttpStatus.NO_CONTENT); 
	
}
//patch -partially update
//Patch URL :  http://localhost:9090/books/1	
@PatchMapping(value = "books/{id}")
public ResponseEntity<Book> partiallyUpdateData(@PathVariable int id,@RequestBody Book b){
	Book partiallyUpdatebook=bs.partiallyUpdateData(id, b);
	if(partiallyUpdatebook!=null) {
		return new ResponseEntity<Book>(partiallyUpdatebook,HttpStatus.OK); 
	}
return new ResponseEntity<Book>(partiallyUpdatebook,HttpStatus.NO_CONTENT); 
}
//Pagination -
//   /booksbypage? pageNumber=1 & size=2
//Quryparameter
//page no start 0 one page have 2 book
///Pagination URL :  http://localhost:9090/booksbypage?pageNumber=1 & size=2
@GetMapping(value = "/booksbypage")
public ResponseEntity<List<Book>> getBookByPage(@RequestParam(defaultValue = "1")  int pageNumber,@RequestParam int size){

	List<Book> books=bs.getProductByPage(pageNumber,size);
	
	return new ResponseEntity<List<Book>>(books,HttpStatus.OK);
	
}
// sorting
///sorting URL :  http://localhost:9090/booksbysort?pageNumber=1 & size=2

@GetMapping(value = "/booksbysort")
public ResponseEntity<List<Book>> getBookBySort(@RequestParam(defaultValue = "price_asc")String sortby){
	List<Book> books=bs.getBookBySort(sortby);
	return new ResponseEntity<List<Book>>(books,HttpStatus.OK);


	
}

}