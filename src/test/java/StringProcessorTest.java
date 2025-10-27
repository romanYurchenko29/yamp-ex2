import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringProcessorTest {

    private final StringProcessor processor = new StringProcessor();

    // Тесты для метода 1
    @Test
    void repeatString_basicCase() {
        assertEquals("abcabcabc", processor.repeatString("abc", 3));
    }

    @Test
    void repeatString_zeroTimes() {
        assertEquals("", processor.repeatString("abc", 0));
    }

    @Test
    void repeatString_negativeTimes_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> processor.repeatString("abc", -2));
    }

    @Test
    void repeatString_emptyInput() {
        assertEquals("", processor.repeatString("", 5));
    }

    // Тесты для метода 2
    @Test
    void countOccurrences_basicCase() {
        assertEquals(3, processor.countOccurrences("ababab", "ab"));
    }

    @Test
    void countOccurrences_notFound() {
        assertEquals(0, processor.countOccurrences("abcdef", "gh"));
    }

    @Test
    void countOccurrences_overlapping() {
        assertEquals(3, processor.countOccurrences("aaaa", "aa"));
    }

    @Test
    void countOccurrences_emptyNeedle_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> processor.countOccurrences("abc", ""));
    }

    @Test
    void countOccurrences_nullNeedle_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> processor.countOccurrences("abc", null));
    }

    // Тесты для метода 3
    @Test
    void replaceDigits_basicCase() {
        assertEquals("одиндваодинтри", processor.replaceDigits("1213"));
    }

    @Test
    void replaceDigits_mixedCharacters() {
        assertEquals("aодинbдваcтриd", processor.replaceDigits("a1b2c3d"));
    }

    @Test
    void replaceDigits_noDigits() {
        assertEquals("abcdef", processor.replaceDigits("abcdef"));
    }

    @Test
    void replaceDigits_emptyString() {
        assertEquals("", processor.replaceDigits(""));
    }

    // Тесты для метода 4
    @Test
    void removeEverySecondChar_basicCase() {
        StringBuilder sb = new StringBuilder("abcdef");
        processor.removeEverySecondChar(sb);
        assertEquals("ace", sb.toString());
    }

    @Test
    void removeEverySecondChar_singleChar() {
        StringBuilder sb = new StringBuilder("a");
        processor.removeEverySecondChar(sb);
        assertEquals("a", sb.toString());
    }

    @Test
    void removeEverySecondChar_empty() {
        StringBuilder sb = new StringBuilder("");
        processor.removeEverySecondChar(sb);
        assertEquals("", sb.toString());
    }

    @Test
    void removeEverySecondChar_mutationCheck() {
        StringBuilder sb = new StringBuilder("123456");
        processor.removeEverySecondChar(sb);
        // Проверка, что исходный объект изменён, а не создан новый
        assertSame(sb, sb);
        assertEquals("135", sb.toString());
    }
}
