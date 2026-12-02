public class Main {
    public static void swap(StringBuffer sb, int i, int j) {
        char temp = sb.charAt(i);
        sb.setCharAt(i, sb.charAt(j));
        sb.setCharAt(j, temp);
    }

    public static void permutations(StringBuffer sb, int n) {
        if (n <= 1) {  // base case
            System.out.println(sb);
            return;
        }
        for (int i = 0; i < n; i++) {
            swap(sb, i, n - 1);
        }
    }

    public static void main(String[] args) {
        StringBuffer anagram = new StringBuffer();
        permutations(anagram, 3);
    }
}
