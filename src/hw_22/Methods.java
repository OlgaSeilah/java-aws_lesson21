package hw_22;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class Methods {
    static void main() {
        List<String> xs = List.of("10", " -3 ", "x", "42");


        displayWordCounts("lmn, vf ab a lmn: ab lmn");
        displaySumOfDigitsInStringList(xs);

    }

    /* will print to the console how many times this or that word occurs
         in a line in sorted order by the number of occurrences,
        and if several lines have the same occurrence, then alphabetically

        String text = "lmn, vf ab a lmn: ab lmn"; - at the entrance.
At the exit
// lmn -> 3
// ab -> 2
// a -> 1
// vf -> 1
         */
    static void displayWordCounts(String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("text is null or empty");
            return;
        }

        // 1. get strings array
        // 1.2 remove excess symbols
        // 2. group strings by string
        // 3. sort by count AND then by alphabet
        // 4. Print like "lmn -> 3"

        String[] words = text.split(" "); // [lmn,, vf, ab, a, lmn:, ab, lmn]

        Map<String, Long> wordsMap = stream(words)
                .map(w -> w.replaceAll("\\W", ""))
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        wordsMap.entrySet().stream()
                .sorted((el1, el2) -> {
                    int res = Long.compare(el2.getValue(), el1.getValue());
                    return res == 0 ? el1.getKey().compareTo(el2.getKey()) : res;
                })
                .forEach(
                        el -> System.out.printf("%s -> %d\n", el.getKey(), el.getValue())
                );
    }

    /*
    * Parsing Numbers from Strings and Calculating the Sum
Input:
List<String> xs = List.of("10", " -3 ", "x", "42");
Task: Keep only valid integers (possibly with a leading -), parse them, and calculate their sum.
Expected result:
49
*/
    static void displaySumOfDigitsInStringList(List<String> stringList) {
        if (stringList == null || stringList.isEmpty()) return;

        int sum = stringList.stream()
                .map(String::trim)
                .filter(el -> el.matches("-?\\d+"))
                .mapToInt(Integer::parseInt)
                .sum();
        System.out.println(sum);
    }





}
