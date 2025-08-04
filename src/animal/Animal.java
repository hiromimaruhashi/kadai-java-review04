package animal;

public class Animal {

	private String name; //名前

	private int year; //年齢


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public Animal(String name, int year) {

		this.name = name;

		this.year = year;

	}

		public void say() {
			System.out.println(name + "です。" + year + "歳です。");


	}


}
