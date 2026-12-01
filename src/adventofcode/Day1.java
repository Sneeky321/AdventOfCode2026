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
            String best = (Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey());
            result *= Integer.parseInt(best);
            map.remove(best);
        }

        System.out.println(result);
    }
}
