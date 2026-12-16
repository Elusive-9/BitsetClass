package butam;

public class Bitset {
	private final static int BITS_IN_A_BYTE = 8;
	
	private final byte[] data;
	private final int byteSize;
	private final int totalBits;
	
	public Bitset(BitsetSize size) {
		this.byteSize = size.getSize();
		this.data = new byte[this.byteSize];
		this.totalBits = byteSize * BITS_IN_A_BYTE;
	}

	public boolean getAtIndex(int index) {
		if (index < 0 || index >= totalBits) {
			throw new ButamException(String.format(
					"Много буташ бита, такъв бит не може да бъде достъпен. Текущият диапазон от индекси е 0 - %d", totalBits - 1));
		}
		
		// достъпваме байта в който се намира поредния index бит
		int currentByte = data[index / BITS_IN_A_BYTE];
		
		// маска която има 1 само на бита който искаме да проверим, ако & двете са 1, връща 1
		int bitsMask = 1 << (index % BITS_IN_A_BYTE);
		
		return (currentByte & bitsMask) != 0;
	}

	public void setAtIndex(int index, boolean value) {
		if (index < 0 || index >= totalBits) {
			throw new ButamException(String.format(
					"Много буташ бита, такъв бит не може да бъде достъпен. Текущият диапазон от индекси е 0 - %d", totalBits - 1));
		}
		
		int bitsMask = 1 << (index % BITS_IN_A_BYTE);
		int currentByteIndex = index / BITS_IN_A_BYTE;
		
		if (value) {
			data[currentByteIndex] |= bitsMask;
		} else {
			data[currentByteIndex] &= ~bitsMask;
		}
	}

	public void fillValues(boolean value) {
		int fillValue = value ? 0xFF : 0x00;
		
		for (int i = 0; i < byteSize; ++i) {
			data[i] = (byte)fillValue;
		}
	}
	
	public void invertValues() {
		for (int i = 0; i < byteSize; ++i) {
			data[i] = (byte)~data[i];
		}
	}
	
	public void clearValues() {
		fillValues(false);
	}
	
	public void printBitValues() throws ButamException {
		for (int i = 0; i < totalBits; ++i) {
			System.out.println(String.format("bit[%d]%d ", i, getAtIndex(i) ? 1 : 0));
		}
	}
}