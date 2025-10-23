package jp.ac.uhe.library.model.media;

public class Dvd {
	
	String title;
	int minutes;
	
	public Dvd(String t, int m) {
		
		title = t;
		minutes = m;
		
	}
	
	public void showInfo() {
		System.out.println("DVD:「" + title + "」 /" + minutes + "分");
	}

}
