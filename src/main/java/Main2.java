import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;

public class Main2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));



        var firstLine = Arrays.stream(reader.readLine().split(" ")).map(Integer::parseInt).toList();
        var window = firstLine.getLast();
        var numbers = Arrays.stream(reader.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        var strBuilder = new StringBuilder();
        var min = numbers[0];
        if(window==0)
        for (int i = 0; i < numbers.length + 1 - window; i++) {
            var nI = numbers[i];
            for (int j = i; j < i + window; j++) {
                var nJ = numbers[j];
                min = nI;
                if (nJ < nI) min = nJ;
            }
            strBuilder.append(min).append("\n");
        }
        writer.write(String.valueOf(strBuilder));



        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}