package jp.ac.uhe.library.model;

public class Book {
	
	String title;
	String author;
	
	public Book(String t,String a){
		
		title = t;
		author = a;
		
	}
	
	public void showInfo() {
		System.out.println("書籍:「" + title + "」/" + author);
	}
}
