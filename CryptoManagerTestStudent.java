/*
 * Class: CMSC203 
 * Instructor: Dr grinberg
 * Description: (Give a brief description for each Class)
 * Due: 07/07/2025
 * Platform/compiler:
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: ___Liya Chekol_______
*/













import junit.framework.TestCase;

public class CryptoManagerTestStudent extends TestCase {

    public void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD!"));
        assertFalse(CryptoManager.isStringInBounds("Hello world!")); // 
        assertFalse(CryptoManager.isStringInBounds("HELLO\tWORLD")); 
    }

    public void testVigenereEncryptionDecryption() {
        String plainText = "SECURE MESSAGE";
        String key = "KEY";
        String encrypted = CryptoManager.vigenereEncryption(plainText, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(plainText, decrypted);
    }

    public void testPlayfairEncryptionDecryption() {
        
        String plainText = "CIPHER TEXT";
        String key = "SECURE";
        String encrypted = CryptoManager.playfairEncryption(plainText, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);

        // Remove space because Playfair ignores them
        assertEquals(plainText.replace(" ", ""), decrypted.replace(" ", ""));
    }
}
