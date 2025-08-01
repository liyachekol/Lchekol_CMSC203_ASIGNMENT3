
/**
 * This is a utility class that encrypts and decrypts a phrase using two
 * different approaches.
 *
 * The first approach is called the Vigenere Cipher. Vigenere encryption
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 *
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph)
 * at a time instead of just one.
 *
 * @author Huseyin Aygun
 * @version 5/3/2025
 */
public class CryptoManager {

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

    public static String vigenereEncryption(String plainText, String key) {
        if (!isStringInBounds(plainText)) {
            return "The selected string is not in bounds, Try again.";
        }
        StringBuilder encrypted = new StringBuilder();
        for (int i = 0; i < plainText.length(); i++) {
            char plainChar = plainText.charAt(i);
            char keyChar = key.charAt(i % key.length());
            int shift = keyChar - 'A';
            char encryptedChar = (char) ((plainChar - LOWER_RANGE + shift) % RANGE + LOWER_RANGE);
            encrypted.append(encryptedChar);
        }
        return encrypted.toString();
    }

    public static String vigenereDecryption(String encryptedText, String key) {
        if (!isStringInBounds(encryptedText)) {
            return "The selected string is not in bounds, Try again.";
        }
        StringBuilder decrypted = new StringBuilder();
        for (int i = 0; i < encryptedText.length(); i++) {
            char encryptedChar = encryptedText.charAt(i);
            char keyChar = key.charAt(i % key.length());
            int shift = keyChar - 'A';
            char decryptedChar = (char) ((encryptedChar - LOWER_RANGE - shift + RANGE) % RANGE + LOWER_RANGE);
            decrypted.append(decryptedChar);
        }
        return decrypted.toString();
    }

    private static char[][] buildMatrix(String key) {
        StringBuilder used = new StringBuilder();

        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (ALPHABET64.indexOf(c) != -1 && used.indexOf(String.valueOf(c)) == -1) {
                used.append(c);
            }
        }

        for (int i = 0; i < ALPHABET64.length(); i++) {
            char c = ALPHABET64.charAt(i);
            if (used.indexOf(String.valueOf(c)) == -1) {
                used.append(c);
            }
        }

        while (used.length() < 64) {
            used.append(ALPHABET64.charAt(0)); // pad if short
        }

        char[][] matrix = new char[8][8];
        int index = 0;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                matrix[row][col] = used.charAt(index++);
            }
        }

        return matrix;
    }

    private static int[] findPosition(char[][] matrix, char c) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (matrix[row][col] == c) return new int[]{row, col};
            }
        }
        throw new IllegalArgumentException("Character not found in matrix: " + c);
    }

    public static String playfairEncryption(String plainText, String key) {
        if (!isStringInBounds(plainText)) {
            return "The selected string is not in bounds, Try again.";
        }
        plainText = plainText.replace(" ", "");
        if (plainText.length() % 2 != 0) plainText += "X";
        char[][] matrix = buildMatrix(key);
        StringBuilder encrypted = new StringBuilder();
        for (int i = 0; i < plainText.length(); i += 2) {
            char a = plainText.charAt(i);
            char b = plainText.charAt(i + 1);
            int[] posA = findPosition(matrix, a);
            int[] posB = findPosition(matrix, b);
            if (posA[0] == posB[0]) {
                encrypted.append(matrix[posA[0]][(posA[1] + 1) % 8]);
                encrypted.append(matrix[posB[0]][(posB[1] + 1) % 8]);
            } else if (posA[1] == posB[1]) {
                encrypted.append(matrix[(posA[0] + 1) % 8][posA[1]]);
                encrypted.append(matrix[(posB[0] + 1) % 8][posB[1]]);
            } else {
                encrypted.append(matrix[posA[0]][posB[1]]);
                encrypted.append(matrix[posB[0]][posA[1]]);
            }
        }
        return encrypted.toString();
    }

    public static String playfairDecryption(String encryptedText, String key) {
        if (!isStringInBounds(encryptedText)) {
            return "The selected string is not in bounds, Try again.";
        }
        char[][] matrix = buildMatrix(key);
        StringBuilder decrypted = new StringBuilder();
        for (int i = 0; i < encryptedText.length(); i += 2) {
            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);
            int[] posA = findPosition(matrix, a);
            int[] posB = findPosition(matrix, b);
            if (posA[0] == posB[0]) {
                decrypted.append(matrix[posA[0]][(posA[1] + 7) % 8]);
                decrypted.append(matrix[posB[0]][(posB[1] + 7) % 8]);
            } else if (posA[1] == posB[1]) {
                decrypted.append(matrix[(posA[0] + 7) % 8][posA[1]]);
                decrypted.append(matrix[(posB[0] + 7) % 8][posB[1]]);
            } else {
                decrypted.append(matrix[posA[0]][posB[1]]);
                decrypted.append(matrix[posB[0]][posA[1]]);
            }
        }
        return decrypted.toString();
    }
}
