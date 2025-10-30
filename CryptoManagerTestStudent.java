import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CryptoManagerTestStudent {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	public void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("MONTGOMERY 2025!"));
        assertFalse(CryptoManager.isStringInBounds("Montgomery 2025!"));
        assertFalse(CryptoManager.isStringInBounds("MoNTGomery #$%^!"));
	}

	@Test
	public void testVigenereEncryption() {
        String plain = "MONTGOMERY 2025!";
        String key = "KEY!";
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(plain, decrypted);
	}

	@Test
	public void testVigenereDecryption() {
        String original = "MONTGOMERY 2025";
        String key = "KEY";
        String encrypted = CryptoManager.vigenereEncryption(original, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(original, decrypted);
	}

	@Test
	public void testPlayfairEncryption() {
		String plainText = "MONTGOMERY 2025!";
        String key = "KEY";
        String encrypted = CryptoManager.playfairEncryption(plainText, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(plainText, decrypted); 
	}

	@Test
	public void testPlayfairDecryption() {
		String original = "JUMP$OVER 99";
        String key = "DOG";
        String encrypted = CryptoManager.vigenereEncryption(original, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(original, decrypted);
	}
	@Test
	public void testEncryptCaesar() {
		assertEquals("UFTUJOH",CryptoManager.caesarEncryption("TESTING", 1));
		assertEquals(";,:;05.G(56;/,9G:;905.", CryptoManager.caesarEncryption("TESTING ANOTHER STRING", 999));
		assertEquals("4188;LC;>80", CryptoManager.caesarEncryption("HELLO WORLD", 300));
	}
	@Test
	public void testDecryptCaesar() {
		assertEquals("TESTING", CryptoManager.caesarDecryption("UFTUJOH", 1));
		assertEquals("TESTING ANOTHER STRING", CryptoManager.caesarDecryption(";,:;05.G(56;/,9G:;905.", 999));
		assertEquals("HELLO WORLD", CryptoManager.caesarDecryption("4188;LC;>80", 300));
	}
}
