public class CountCharacter {

    public static void main(String[] args) {
        String word = "banana";

        // Should print 3
        System.out.println(countCharacter(word, 'a'));
    }

    /**
     * Returns the number of times target occurs in s.
     *
     * Example:
     * countCharacter("hello", 'l') returns 2.
     *
     * @param s the String to search
     * @param target the character to look for
     * @return number of occurrences of target
     */
    public static int countCharacter(String s, char target) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                result++;
            }
        }

        return result;
    }
}
