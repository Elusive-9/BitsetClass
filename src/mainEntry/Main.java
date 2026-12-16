package mainEntry;

import butam.Bitset;
import butam.BitsetSize;
import butam.ButamException;

public class Main {
	public static void main(String[] args) throws ButamException {
		Bitset bitset = new Bitset(BitsetSize.BIT_32);
		bitset.fillValues(true);
		bitset.printBitValues();
		
		System.out.println();
		
		bitset.setAtIndex(32, false);
		bitset.printBitValues();
	}
}