package practice;

import java.util.*;

public class CoolNumbers {

    private static final String[] LETTERS = {"A", "B", "E", "K", "M", "H", "O", "P", "C", "T", "Y", "X"};


    public static List<String> generateCoolNumbers() {

        List<String> numbers = new ArrayList<>(2_000_000);

        for ( String x : LETTERS ) {
            for (String y : LETTERS) {
                for ( String z : LETTERS) {
                        for (int n = 111; n <= 999; n += 111) {
                            for ( int r = 1; r <= 199; r ++) {

                            String region = ( r < 10) ? "0" + r : "" + r;
                            String number = x + n + y + z + region;

                            numbers.add(number);
                        }
                    }
                }
            }


        }
        return numbers;
    }

    public static boolean bruteForceSearchInList(List<String> list, String number) {
        for ( String s : list ) {
            if ( s.equals(number) ) {
                return true;
            }
        }
        return false;
    }

    public static boolean binarySearchInList(List<String> sortedList, String number) {
        return Collections.binarySearch(sortedList, number) >= 0;
    }

    public static boolean searchInHashSet(HashSet<String> hashSet, String number) {
        return hashSet.contains(number);
    }

    public static boolean searchInTreeSet(TreeSet<String> treeSet, String number) {
        return treeSet.contains(number);
    }

}
