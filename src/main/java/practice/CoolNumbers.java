package practice;

import java.sql.Array;
import java.util.*;
import java.util.stream.Stream;

public class CoolNumbers {

    public static final ArrayList<String> coolNumbers = new ArrayList<>();

    private static final char[] letters = {'А','В','Е','К','М','Н','О','Р','С','Т','У','Х'};

    public static char generateRandomLetter(){
        Random rand = new Random();
        return letters[rand.nextInt(letters.length)];
    }

    public static int generateRandomNumber(){
        Random rand = new Random();
        return rand.nextInt(10);
    }

    public static List<String> generateCoolNumbers() {
        Random rand = new Random();

        for (int i = 0; i <= 2000000; i++) {
            StringBuilder carPlate = new StringBuilder();
            carPlate.append(generateRandomLetter());

            carPlate.append(generateRandomNumber());
            carPlate.append(generateRandomNumber());
            carPlate.append(generateRandomNumber());

            carPlate.append(generateRandomLetter());
            carPlate.append(generateRandomLetter());

            if (rand.nextBoolean()) {
                carPlate.append("1");
                carPlate.append(generateRandomNumber());
                carPlate.append(generateRandomNumber());
            } else {
                carPlate.append(generateRandomNumber());
                carPlate.append(generateRandomNumber());
            }

            String carPlateString = carPlate.toString();
            coolNumbers.add(carPlateString);
        }

        return coolNumbers;
    }

    public static boolean bruteForceSearchInList(List<String> list, String number) {
        long time = System.nanoTime();
        for (String coolNumber : list) {
            if (coolNumber.equals(number)) {
                System.out.println(System.nanoTime() -  time);
                return true;
            }
        }
        return false;
    }

    public static boolean binarySearchInList(List<String> sortedList, String number) {
        int index = Collections.binarySearch(sortedList, number);
        return index >= 0;
    }

    public static boolean searchInHashSet(HashSet<String> hashSet, String number) {
        return hashSet.contains(number);
    }

    public static boolean searchInTreeSet(TreeSet<String> treeSet, String number) {
        return treeSet.contains(number);
    }

}
