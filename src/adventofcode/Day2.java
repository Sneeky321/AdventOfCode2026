package adventofcode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(
                Path.of("src/inputs/day02.txt")
        );

        input = input.strip();

        part1(input);
    }

    private static void part1(String input){
        int result = 0;

        char[] way = {'r', 'o', 'y', 'g', 'b', 'v'};

        int i = 0;

        int target = 0;

        int currentPosIndex = 0;

        int distance;

        while(i < input.length()){
            for(int j = 0; j < way.length; j++){
                if(input.charAt(i) == way[j]){
                    target = j;
                }
            }
            distance = (target - currentPosIndex + 6) % 6;
            currentPosIndex = target;

            if(distance == 0){
                distance = 6;
            }

            result += distance;

            i++;
        }

        System.out.println(result);
    }
}
