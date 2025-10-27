public class StringProcessor {

    public String repeatString(String s, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("N must be non-negative");
        }
        if (n == 0 || s == null || s.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder(s.length() * n);
        result.append(s.repeat(n));
        return result.toString();
    }

    public int countOccurrences(String text, String sub) {
        if (sub == null || sub.isEmpty()) {
            throw new IllegalArgumentException("Substring must not be null or empty");
        }
        if (text == null || text.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            count++;
            index += 1; // для пересекающихся вхождений
        }
        return count;
    }

    public String replaceDigits(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '1' -> result.append("один");
                case '2' -> result.append("два");
                case '3' -> result.append("три");
                default -> result.append(c);
            }
        }
        return result.toString();
    }

    public void removeEverySecondChar(StringBuilder sb) {
        if (sb == null || sb.length() <= 1) {
            return;
        }

        int writeIndex = 0;
        for (int i = 0; i < sb.length(); i++) {
            if (i % 2 == 0) {
                sb.setCharAt(writeIndex++, sb.charAt(i));
            }
        }
        sb.setLength(writeIndex);
    }
}