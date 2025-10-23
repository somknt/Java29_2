package jp.ac.uhe.library.app;
import jp.ac.uhe.library.model.Book;
import jp.ac.uhe.library.model.Magazine;
import jp.ac.uhe.library.model.media.Dvd;


public class Main {

	public static void main(String[] args) {
		
		Book b = new Book("コンストラクターチェーンソーマン","藤木タシキ");
		Magazine m = new Magazine("週刊少年Eclipse", 12);
		Dvd d = new Dvd("燃えよオブジェクト指向", 58);
		
		b.showInfo();
		m.showInfo();
		d.showInfo();
		
	}

}
