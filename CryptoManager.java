/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
    	if(!isStringInBounds(plainText)) {
    		return "The Selected String is not in bounds, please try again.";
    	}
    	//Array for characters
          char[] arr = new char[plainText.length()];
          //key length
          int keyArr = key.length();
          //Loop to get each char
          for(int i =0; i < plainText.length();i++) {
        	  // get the current character from plainText
        	  char current = plainText.charAt(i);
        	  //get the character from key at the same position
        	  char keyChar = key.charAt(i % keyArr);
        	  //subtract key character to get shift
        	  int shift = keyChar - LOWER_RANGE;
        	  //move the character forward
        	  int shiftedValue = (current - LOWER_RANGE + shift) % RANGE + LOWER_RANGE;
        	  //put the encrypted character in the array
        	  arr[i]=(char)shiftedValue;
          }
          //return the encrypted array
          return new String(arr);
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
    	 //to be implemented by students
    	//test string
    	if(!isStringInBounds(encryptedText)) {
    		return "The Selected String is not in bounds, please try again.";
    	}
    	//array to hold deciphered characters
    	char[] decrypted = new char[encryptedText.length()];
    	//hold key length
    	int keyIndex = key.length();
    	//go through each character using for loop
    	for(int i = 0; i < encryptedText.length();i++) {
    		//character from encrypted string
    		char encrypted = encryptedText.charAt(i);
    		//get the character at same position from key
    		char keyChar = key.charAt(i%keyIndex);
    		//shift value
    		int shift = keyChar - LOWER_RANGE;
    		//move encrypted character backwards
    		int shiftVal = (encrypted - LOWER_RANGE - shift + RANGE) %RANGE + LOWER_RANGE;
    		//Put deciphered character in array
    		decrypted[i]=(char)shiftVal;
    	}
    	return new String(decrypted);
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    public static String playfairEncryption(String plainText, String key) {
         //to be implemented by students
    	if(!isStringInBounds(plainText)) {
    		return "The Selected String is not in bounds, please try again";
    	}
    	//if its an odd length put an x at the end
    	if(plainText.length() % 2 !=0){
			plainText +="X";
		}
    	int row=0, col=0;
    	
    	//make the 8x8 array
    	char[][] matrix = new char[8][8];
    	// input characters from key
    	boolean[] used = new boolean[RANGE];
    	
    	for(int i = 0; i<key.length();i++) {
    		char currentChar = key.charAt(i);
    		
    		//loop to check char is unused 
    		if(currentChar >= LOWER_RANGE && currentChar <= UPPER_RANGE && !used[currentChar-LOWER_RANGE]) {
    			matrix[row][col]=currentChar;
    			used[currentChar-LOWER_RANGE]=true;
    			col++;
    			if(col==8) {
    				col=0;
    				row++;
    			}
    		}
    	}
    	
    	//fill in matrix 
    	for(char c = LOWER_RANGE; c <=UPPER_RANGE;c++) {
    		if(!used[c-LOWER_RANGE]) {
    			//put char in matrix
    			matrix[row][col]=c;
    			used[c-LOWER_RANGE]=true;
    			col++;
    			if(col==8) {
    				col=0;
    				row++;
    			}
    		}
    	}
    	//encrypt string
    	char[] encrypt = new char[plainText.length()];
    	
    	//make pairs of characters
    	for(int i = 0; i<plainText.length();i+=2) {
    		char first = plainText.charAt(i);
    		char second = (i+1 < plainText.length())? plainText.charAt(i+1):'X';
    		//hold position
    		int row1 = 0, col1=0,row2=0,col2=0;
    		
    		//find char position
    		for(int r = 0;r<8;r++) {
    			for(int c =0;c<8;c++) {
    				if(matrix[r][c]==first) {
    					row1=r;
    					col1=c;
    				}
    				if(matrix[r][c]==second) {
    					row2=r;
    					col2=c;
    				}
    			}
    		}
    		//replace with char to right when same row
    		if(row1==row2) {
        		encrypt[i]=matrix[row1][(col1 + 1)%8];
        		encrypt[i+1]=matrix[row2][(col2 + 1)%8];
        	}
    		//same column replace with char below
    		else if(col1==col2) {
    			encrypt[i]=matrix[(row1+1)%8][col1];
    			encrypt[i+1]=matrix[(row2+1)%8][col2];
    		}
    		//if rectangle swap columns of letters
    		else {
    			encrypt[i]=matrix[row1][col2];
    			encrypt[i+1]=matrix[row2][col1];
    		}
    	}
    	return new String(encrypt);
    	
    	
    	
    }

    
    public static String playfairDecryption(String encryptedText, String key) {
         //to be implemented by students
    	if(!isStringInBounds(encryptedText)) {
    		return "The Selected string is not in bounds, please try again";
    	}
    	//make matrix
    	char[][] matrix = new char[8][8];
    	boolean[]used = new boolean[RANGE];
    	int row = 0, col=0;
    	
    	//add from key
    	for(int i = 0; i<key.length();i++) {
    		char current = key.charAt(i);
    		if(current >= LOWER_RANGE && current <= UPPER_RANGE && !used[current-LOWER_RANGE]) {
    			matrix[row][col] = current;
    			used[current-LOWER_RANGE]=true;
    			col++;
    			if(col==8) {
    				col=0;
    				row++;
    			}
    		}
    	}
    	//fill with unused char
    	for(char c = LOWER_RANGE;c<=UPPER_RANGE;c++) {
    		//check bound
    		if(!used[c-LOWER_RANGE]) {
    			matrix[row][col]=c;
    			used[c-LOWER_RANGE]=true;
    			col++;
    			//move to next col
    			if(col==8) {
    				col=0;
    				row++;
    			}
    		}
    		
    	}
    	char[] decrypted = new char[encryptedText.length()];
    	
    	//go through text in pairs
    	for(int i = 0;i<encryptedText.length();i+=2) {
    		char first = encryptedText.charAt(i);
    		char second = encryptedText.charAt(i+1);
    		
    		//hold position of char
    		int row1=0,col1=0,row2=0,col2=0;
    		
    		
    		//find position of char
    		
    		for(int r=0;r<8;r++) {
    			for(int c =0; c<8; c++) {
    				if(matrix[r][c]==first) {
    					row1=r;
    					col1=c;
    				}
    				if(matrix[r][c]==second) {
    					row2=r;
    					col2=c;		
    				}
    			}
    		}
    		
    		//replace each with char to right
    		if(row1==row2) {
    			decrypted[i]=matrix[row1][(col1+7)%8];
    			decrypted[i+1]=matrix[row2][(col2+7)%8];
    		}
    		else if(col1==col2) {
    			decrypted[i]=matrix[(row1+7)%8][col1];
    			decrypted[i+1]=matrix[(row2+7)%8][col2];
    		}
    		else {
    			decrypted[i]=matrix[row1][col2];
    			decrypted[i+1]=matrix[row2][col1];
    		}
    		
    	}
    	
    	//turn char array into string
    	String result = new String(decrypted);
    	if(result.endsWith("X")) {
    		result = result.substring(0,result.length()-1);
    	}
    	return result;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
	//to be implemented by students
    	String encrypted="";//initialize string
    	
    	for(int i = 0;i<plainText.length();i++) {
    		char thisChar = plainText.charAt(i);
    		 
    		int x =(int)thisChar+key;
    		
    		while(x>(int)UPPER_RANGE) {
    			x-=(int)RANGE;
    		}
    		encrypted+=(char)x;
    	}
    	return encrypted;
    	
    	
    	
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
	//to be implemented by students
    	String encrypted = "";
    	for(int i = 0; i < encryptedText.length();i++) {
    		char current = encryptedText.charAt(i);
    		
    		int x = (int)current-key;
    		
    		while(x<(int)LOWER_RANGE) {
    			x+=(int)RANGE;
    		}
    		encrypted+=(char)x;
    	}
    	return encrypted;
    }    

}
