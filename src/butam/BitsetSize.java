package butam;

public enum BitsetSize {
	BIT_8(1),
	BIT_16(2),
	BIT_32(4),
	BIT_64(8);
	
	private int value;
	
	private BitsetSize(int value) {
		this.value = value;
	}
	
	public int getSize() {
		return value;
	}
}