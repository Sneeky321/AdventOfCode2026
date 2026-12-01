package adventofcode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(
                Path.of("src/inputs/day01.txt")
        );

        part1(input);
        part2(input);
    }

    private static void part1(List<String> input){
        Map<String, Integer> map = new HashMap<>();

        for(String number : input){
            if(!map.containsKey(number)){
                map.putIfAbsent(number, 1);
            } else{
                map.put(number, map.get(number) + 1);
            }
        }

        int result = 1;

        for(int i = 0; i < 3; i++){
            String max = (Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey());
            result *= Integer.parseInt(max);
            map.remove(max);
        }

        System.out.println(result);
    }

    private static void part2(List<String> input){
        Map<String, Integer> map = new HashMap<>();

        for(String number : input){
            if(!map.containsKey(number)){
                map.putIfAbsent(number, 1);
            } else{
                map.put(number, map.get(number) + 1);
            }
        }

        int result = 1;

        for(int i = 0; i < 3; i++){
            String min = (Collections.min(map.entrySet(), Map.Entry.comparingByValue()).getKey());
            result *= Integer.parseInt(min);
            map.remove(min);
        }

        System.out.println(result);
    }
}
