class IngredientBox extends Box {
	private int size;
	private String name;
	@Override
	public boolean comsume() {//박스에 들어있는 재표를 일정량 소비
		recipe();
		
		return false;
	}
	@Override
	public void print() { // 박스에 들어 있는 량을 **문자로 출력
		
	}
	public void recipe() {
		int coffee;	
		int prim;
		int sugar;
	}
	public void menu() {
		
	}
	public IngredientBox(String name, int size) {
		this.name = name; this.size = size;
		super(size);
	}
	public static void main(String[] args) {
		System.out.println("***** 청춘 커피 자판기 입니다. *****");
		while (true) {
			System.out.println("커피 "+"" );
			System.out.print("다방커피:1,설탕커피:2,블랙커피:3,종료:4>>");
		}
	}
}
