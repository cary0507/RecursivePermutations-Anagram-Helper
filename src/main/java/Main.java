import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void swap(StringBuffer sb, int i, int j) {
        char temp = sb.charAt(i);
        sb.setCharAt(i, sb.charAt(j));
        sb.setCharAt(j, temp);
    }

    public static void permutations(StringBuffer sb, ArrayList<String> arrangements, int n) {
        if (n == 1) {  // base case
            arrangements.add(sb.toString().toLowerCase());  // Case-insensitive
        } else {
            for (int i = 0; i < n; i++) {
                swap(sb, i, n - 1);
                permutations(sb, arrangements, n - 1);
                swap(sb, i, n - 1);  // Swap them back
            }
        }
    }

    public static void setUpDictionary(ArrayList<String> existWords, String filepath) {
        Scanner input = null;
        try {
            input = new Scanner(new File(filepath));
            while (input.hasNext()) {
                existWords.add(input.next().toLowerCase());  // Case-insensitive
            }
        } catch (FileNotFoundException e) {
            System.out.println("***  Can't open " + filepath + " ***");
            System.exit(1);
        }
    }

    public static void printArrList(ArrayList<String> arr) {
        for (String s : arr) {
            System.out.println(s);
        }
    }

    public static int binSearchString(String sb, ArrayList<String> dict, int left, int right) {
        if (left <= right && left <= dict.size()) {
            int mid = left + (right - left) / 2;
            int delta = sb.compareToIgnoreCase(dict.get(mid));
            if (delta > 0) {  // Right size
                return binSearchString(sb, dict, mid + 1, right);
            }
            if (delta < 0) {  // Left side
                return binSearchString(sb, dict, left, mid - 1);
            }
            return mid;
        }
        return -1;
    }

    public static void verifyWords(ArrayList<String> allArrangements, ArrayList<String> existWords,
                                   ArrayList<String> matchedWords) {
        for (String s : allArrangements) {
            if (binSearchString(s, existWords, 0, existWords.size()) != -1) {
                matchedWords.add(s);
            }
        }
    }

    public static void main(String[] args) {
        final String DICTIONARY_FILE = "src/main/resources/WordList.txt";
        ArrayList<String> allArrangements = new ArrayList<>();
        ArrayList<String> existWords = new ArrayList<>();
        ArrayList<String> matchedWords = new ArrayList<>();
        StringBuffer anagram = new StringBuffer("itseln");

        // All uses lower case to make case-insensitive
        setUpDictionary(existWords, DICTIONARY_FILE);
        permutations(anagram, allArrangements, anagram.length());  // Pass by reference
        verifyWords(allArrangements, existWords, matchedWords);
        System.out.println("Valid words from the anagram '" + anagram + "':");
        printArrList(matchedWords);  // Output valid words
    }
}
