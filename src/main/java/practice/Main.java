package practice;

import java.util.*;

public class Main {
    /*
    TODO:
     - реализовать методы класса CoolNumbers
     - посчитать время поиска введимого номера в консоль в каждой из структуры данных
     - проанализоровать полученные данные
     */
    public static void main(String[] args) {

        List<String> numbers = CoolNumbers.generateCoolNumbers();

        List<String> sortedList = new ArrayList<>(numbers);
        Collections.sort(sortedList);

        HashSet<String> hashSet = new HashSet<>(numbers);
        TreeSet<String> treeSet = new TreeSet<>(hashSet);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to search ( like A111BC197 ): ");
        String number = sc.nextLine();

        long start = System.nanoTime();
        boolean found = CoolNumbers.bruteForceSearchInList(numbers, number);
        long time = System.nanoTime() - start;
        System.out.println("Linear Search Time: " + (found ? "Number found" : "Number not found") +
                ", search took " + time + " nanoseconds");



        start = System.nanoTime();
        boolean foundBinary = CoolNumbers.binarySearchInList( sortedList, number);
        time = System.nanoTime() - start;
        System.out.println("Binary Search Time: " + (found ? "Number found" : "Number not found") +
                ", search took " + time + " nanoseconds");

        start = System.nanoTime();
        found = CoolNumbers.searchInHashSet(hashSet, number);
        time = System.nanoTime() - start;
        System.out.println("Hash Set search took " + (found ? "Number found" : "Number not found") +
                ", search took " + time + " nanoseconds");


        start = System.nanoTime();
        found = CoolNumbers.searchInTreeSet(treeSet, number);
        time = System.nanoTime() - start;
        System.out.println("Tree Set search took " + (found ? "Number found" : "Number not found") +
                ", search took " + time + " nanoseconds");


    }
    }
