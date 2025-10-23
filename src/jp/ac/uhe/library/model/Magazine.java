package jp.ac.uhe.library.model;

public class Magazine {
	
	String title;
	int issue;
	
	public Magazine(String t,int i){
		
		title = t;
		issue = i;
		
	}
	
	public void showInfo() {
		System.out.println("雑誌:「" + title + "」　第" + issue +"号");
	}

}
