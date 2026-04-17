abstract class Box {
	protected int size;
	public Box(int size) {
		this.size = size;
	}
	public boolean isEmpty() {return size ==0;}
	public abstract boolean comsume();
	public abstract void print();
	
}
