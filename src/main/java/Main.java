import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;


public class Main {


    public static void main(String[] args) throws IOException {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
//
//
//        System.out.println(Arrays.toString(getArrayElementPow(new Integer[]{-6, -4, 4, 6, 7, 8, 9})));
//        System.out.println(Arrays.toString(getArrayInTwo(new int[]{-6, -4, 4, 6, 7, 8, 9})));


        guess(1, 123345);

    }

    static String query(int y) {
        var x = 1233;
        if (x==y) return "equals";
        if (x<y) return "smaller";
        else return "greater";
    }

    static void guess(Integer lower, Integer upper) {
        var middle = (lower + upper) / 2;
        var answer = query(middle);
        System.out.println(answer);
        if (Objects.equals(answer, "equals")) return;
        if (Objects.equals(answer, "smaller")){
            guess(lower, middle - 1);
        }
        else{
            guess(middle + 1, upper);
        }
    }


    public static Integer[] getArrayElementPow(Integer[] array) {
        var firstIndex = 0;
        var lastIndex = array.length - 1;
        var newArray = new Integer[array.length];
        var lastIndexOfNewArray = newArray.length - 1;
        while (firstIndex <= lastIndex) {
            var firstNumber = Math.abs(array[firstIndex]);
            var lastNumber = Math.abs(array[lastIndex]);
            if (firstNumber >= lastNumber) {
                newArray[lastIndexOfNewArray] = (int) Math.pow(firstNumber, 2);
                firstIndex++;
                lastIndexOfNewArray--;
            } else {
                newArray[lastIndexOfNewArray] = (int) Math.pow(lastNumber, 2);
                lastIndex--;
                lastIndexOfNewArray--;
            }
        }
        return newArray;
    }


    static int[] getArrayInTwo(int[] numbers) {
        for (int currentIndex = 0; currentIndex < numbers.length - 1; currentIndex++) {
            var nextIndex = currentIndex + 1;
            var number = Math.abs(numbers[currentIndex]);
            var number2 = Math.abs(numbers[nextIndex]);
            if (number == number2 || number < number2) {
                if (currentIndex == numbers.length - 2) numbers[nextIndex] = ((int) Math.pow(number2, 2));
                numbers[currentIndex] = ((int) Math.pow(number, 2));
            } else {
                numbers[currentIndex] = ((int) Math.pow(number2, 2));
                numbers[nextIndex] = number;
            }
        }
        return numbers;
    }

    /**
     * Создайте метод, который генерирует матрицу N x N
     * с уникальными числами от 1 до N*N и возвращает ей в виде списка списков
     *
     * @param n
     * @param x
     * @return
     */
    static Long[][] getMatrix(Long n, Long x) {
        long maxNumber = n * x;
        var allNumbers = new ArrayList<Long>();
        for (long i = 1; i <= maxNumber; i++) {
            allNumbers.add(i);
        }
        Collections.shuffle(allNumbers);


        var matrix = new Long[Math.toIntExact(n)][Math.toIntExact(x)];
        var index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = allNumbers.get(index++);
            }
        }
        return matrix;
    }

    /**
     * Реализован метод, который возвращает сумму цифр числа пока результат не станет однозначным числом
     * Пример: 987 -> 9 + 8 + 7 = 24 -> 2 + 4 = 6
     *
     * @param number
     * @return
     */

    static Integer getSumFromNumber(Integer number) {
        if (number < 10) return number;
        var list = new ArrayList<Integer>();
        var digital = number;

        while (digital > 0) {
            list.add(digital % 10);
            digital /= 10;
        }
        var sum = list.stream().reduce(0, Integer::sum);
        return getSumFromNumber(sum);
    }

    /**
     * Словарь синонимов
     * <p>
     * Ввод :
     * 3
     * Hello Hi
     * Bye Goodbye
     * List Array
     * Goodbye
     * Вывод:
     * Bye
     *
     * @throws IOException
     */
    static void findSynonym() throws IOException {
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var words = new ArrayList<String>();
        for (String str : input) {
            words.addAll(List.of(str.split(" ")));
        }
        words.removeFirst();
        var needFindWord = words.removeLast();
        var indexWord = words.indexOf(needFindWord);
        if (indexWord % 2 != 0) System.out.println(words.get(indexWord - 1));
        else System.out.println(words.get(indexWord + 1));


    }

    static void findMinInWindow() throws IOException {
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var firstLine = Arrays.stream(input.getFirst().split(" ")).map(Integer::parseInt).toList();
        var window = firstLine.getLast();
        var numbers = new ArrayDeque<Integer>(Arrays.stream(input.get(1).split(" ")).map(Integer::parseInt).toList());
        var strBuilder = new StringBuilder();
        var counter = 0;
        var min = numbers.removeFirst();

        while (numbers.isEmpty()) {

            if (counter < window) {
                strBuilder.append(min).append("\n");
                numbers.removeFirst();
                counter = 0;
            }
            counter++;
        }

        System.out.println(strBuilder);

//        var counter = 1;
//        var outputLine = numbers.length - window + 1;
//        var min = 1;
//        for (int i = 0; i < numbers.length + 1 - window; i++) {
//            if (outputLine <= counter) break;
//            var nI = numbers[i];
//            min = nI;
//            for (int j = i; j < i + window; j++) {
//                var nJ = numbers[j];
//
//                if (nJ < nI) min = nJ;
//            }
//
//
//            strBuilder.append(min).append("\n");
//            counter++;
//
//        }
    }


    //11. Наибольшее произведение двух чисел
    static void maxTwoNumb() throws IOException {
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var numbers = Arrays.stream(input.getFirst().split("\\s+")).map(Integer::parseInt).sorted().toList();

        long numA = numbers.getFirst();
        long numB = numbers.get(1);
        long numC = numbers.get(numbers.size() - 2);
        long numD = numbers.getLast();
        if (numA * numB > numC * numD) System.out.println(numA + " " + numB);
        else System.out.println(numC + " " + numD);

    }

    static void findTheBigRectangle() throws IOException {

        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var numbers = new ArrayDeque<>(Arrays.stream(input.getFirst().split(" ")).map(Integer::parseInt).toList());
        numbers.removeFirst();
        var max = numbers.stream().max(Comparator.naturalOrder()).orElseThrow();
        var count = 0;
        var recHeight = 0;

        while (numbers.isEmpty()) {
            var recCurrent = numbers.removeLast();
            if (recCurrent >= recHeight) {
                recHeight = recCurrent;
                count++;
            }


        }

    }

    static Integer countWord() throws IOException {

        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var set = new HashSet<String>();
        for (String str : input) {
            set.addAll(Arrays.stream(str.split(" ")).filter(e -> !e.isBlank()).toList());
        }
        return set.size();
    }


    static void printHistogram(String s) {
        var map = new TreeMap<Character, Integer>();
        var strBuilder = new StringBuilder();
        char[] c = s.toCharArray();

        for (Character cha : c) {
            map.put(cha, map.getOrDefault(cha, 0) + 1);
        }

        int maxValue = map.values().stream().max(Comparator.naturalOrder()).orElseThrow();
        var counter = maxValue;
        for (int i = 0; i < maxValue; i++) {
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                if (entry.getValue() < counter)
                    strBuilder.append(" ");
                if (entry.getValue() >= counter)
                    strBuilder.append("#");
            }
            counter -= 1;
            strBuilder.append("\n");
        }
        map.keySet().forEach(strBuilder::append);
        System.out.print(strBuilder);

    }


    static Boolean isSameNumber(Integer x, Integer y) {
        Function<Integer, int[]> getCountEachNumber = number -> {
            var arrayNumbers = new int[10];
            while (number > 0) {
                var lastNum = number % 10;
                arrayNumbers[lastNum] += 1;
                number /= 10;
            }
            return arrayNumbers;
        };

        var xArray = getCountEachNumber.apply(x);
        var yArray = getCountEachNumber.apply(y);
        for (int i = 0; i < 10; i++) {
            if (xArray[i] != yArray[i]) return false;
        }
        return true;
    }


    /**
     * Из строки AAAABBBCCXYZDDDDEEEFFFAAAAAABBBBBBBBBBBBBBBBBBBBBBBBBBBB
     * сделать A4B3C2XYZD4E3F3A6B28
     *
     * @param word
     */
    static void countEachCharInWord(String word) {
        var strBuilder = new StringBuilder();
        if (!word.isEmpty()) {
            var count = 1;
            var chars = word.toCharArray();
            char c = chars[0];
            for (int i = 1; i < chars.length; i++) {
                if (c == chars[i]) count++;
                else if (c != chars[i]) {
                    if (count == 1) strBuilder.append(c);
                    else strBuilder.append(c).append(count);
                    c = chars[i];
                    count = 1;
                }
            }
            strBuilder.append(c).append(count);
            System.out.println(strBuilder);
        }
    }

    /**
     * Нахождение всех строк самой минимальной длинны.
     * Сначала находим самую короткую строку, а потом собираем все строки такой длины
     *
     * @param words
     */
    static void findAllMinWords(String[] words) {
        var strBuilder = new StringBuilder();
        var minLen = words[0].length();
        for (int i = 1; i < words.length; i++) {
            var wordLeg = words[i].length();
            if (wordLeg < minLen) minLen = wordLeg;
        }
        for (String word : words) {
            if (word.length() == minLen) strBuilder.append(word).append(" ");
        }
        System.out.println(strBuilder);
    }


    /**
     * Нахождение двух максимальных чисел
     *
     * @param numbers
     */
    static void findTwoMaxNumber(Integer[] numbers) {
        if (numbers != null && numbers.length > 2) {
            var maxA = numbers[0];
            var maxB = numbers[1];
            if (maxA < maxB) {
                var min = maxA;
                maxA = maxB;
                maxB = min;
            }
            for (int i = 2; i < numbers.length; i++) {
                var number = numbers[i];
                if (maxA < number) {
                    maxB = maxA;
                    maxA = number;
                } else if (maxB < number) {
                    maxB = number;
                }
            }
            System.out.println(maxB + " " + maxA);
        }
    }

    /**
     * Находит максимальное число в последовательности числе
     *
     * @param numbers
     * @return
     */
    static Integer findMaxNumber(Integer[] numbers) {
        var result = numbers[0];
        for (Integer number : numbers) {
            if (result < number) result = number;
        }
        return result;

    }

    /**
     * Проверяет, что слово палиндромом
     *
     * @param word
     * @return
     */
    static Boolean isPalindrome(String word) {
        char[] arrayChar = word.toCharArray();
        var leftIndex = 0;
        var rightIndex = arrayChar.length - 1;
        while (leftIndex <= rightIndex) {
            if (arrayChar[leftIndex] != (arrayChar[rightIndex])) return false;
            leftIndex++;
            rightIndex--;
        }
        return true;
    }

    /**
     * Дана последовательность неотрицательных целых чисел a 1 , … , a n a1​,…,an​. Вычислите
     * max ⁡ a i ⋅ a j , 1 ≤ i ≠ j ≤ n . maxai​⋅aj​,1≤i=j≤n.
     * Обратите внимание, что i i и j j должны быть разными, хотя в каких-то случаях можно наблюдать, что a i = a j ai​=aj​.
     * Формат ввода
     * Первая строка содержит целое число n n. Следующая строка содержит n n неотрицательных целых чисел a 1 , … , a n a1​,…,an​ (разделены пробелами).
     * Ограничения: 2 ≤ n ≤ 2 ⋅ 1 0 5 2≤n≤2⋅105; 0 ≤ a 1 , … , a n ≤ 2 ⋅ 1 0 5 0≤a1​,…,an​≤2⋅105.
     * Формат вывода
     * Максимальное попарное произведение.
     * Ввод:
     * 3
     * 1 2 3
     * Вывод:
     * 6
     */
    static void maxComposition() throws IOException {
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var sortedList = new ArrayList<>(Arrays.stream(input.get(1).split(" ")).map(Long::parseLong).distinct().sorted().toList());
        Collections.reverse(sortedList);
        Long one = sortedList.getFirst();
        Long two = 0L;
        for (Long number : sortedList) {
            if (!Objects.equals(one, number)) {
                two = number;
                break;
            } else two = number;
        }
        System.out.println(one * two);
    }


    /**
     * Необходимо вычислить "кривую" сумму двух строк A A и B B одинаковой длины.
     * "Кривой" суммой двух строк называется операция следующего вида:
     * C = A + B = A 1 B 1 A 2 B 2 … A n − 1 B n − 1 A n B n
     * C=A+B=A1​B1​A2​B2​…An−1​Bn−1​An​Bn​
     * Где n n -- длина строк A A и B B.
     * Формат ввода
     * В первой строке записано целое число n n ( 1 ≤ n ≤ 10 1≤n≤10).
     * Вторая строка содержит строку A A. ( A i ∈ { a , b , … , z } Ai​∈{a,b,…,z}).
     * Третья строка содержит строку B B. ( B i ∈ { a , b , … , z } Bi​∈{a,b,…,z}).
     * Формат вывода
     * Выведите одну строку, содержащую строку С = A + B С=A+B.
     * <p>
     * Ввод:
     * 5
     * abaca
     * bdaef
     * Вывод:
     * abbdaaceaf
     */
    static void sumTwoString() throws IOException {
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        var countCharEachString = Integer.parseInt(input.getFirst());
        StringBuilder stringBuilder = new StringBuilder(countCharEachString * 2);

        for (int i = 0; i < countCharEachString; i++) {
            var stringOne = input.get(1);
            var stringTwo = input.get(2);
            stringBuilder.append(stringOne.charAt(i)).append(stringTwo.charAt(i));
        }
        System.out.println(stringBuilder);
    }

    /**
     * Задача-разминка: найдите сумму двух чисел.
     * Формат ввода
     * Целые числа a a и b b на одной строке (разделённые пробелом).
     * Ограничения: 0 ≤ a , b ≤ 9 0≤a,b≤9.
     * Формат вывода
     * Сумма a и  b.
     */
    static void sumMethod() throws IOException {

        try (var reader = new BufferedReader(new FileReader("src/main/resources/input.txt"))) {
            while (reader.ready()) {
                var numbers = reader.readLine();
                int spaceIndex = numbers.indexOf(' ');
                int a = Integer.parseInt(numbers.substring(0, spaceIndex));
                int b = Integer.parseInt(numbers.substring(spaceIndex + 1));
                System.out.println(a + b);
            }
        }
    }


    /**
     * Изначально у вас есть пустая очередь с приоритетом. Далее вам поступает q q запросов. Каждый запрос одного из следующих типов:
     * Запрос первого типа: добавить число x x в очередь.
     * Запрос второго типа: достать число с наибольшим значением из очереди.
     * После каждого запроса необходимо вывести число, которое находится сейчас на вершине очереди с приоритетом (то есть максимальный элемент).
     * Если очередь пуста, выведите -1.
     * Гарантируется, что если вам поступил запрос второго типа, то очередь к этому моменту не была пустой.
     * Формат входных данных
     * Первая строка содержит единственное число q q — количество запросов.
     * Далее следует q q строк. Каждая из этих строк может иметь один из следующих видов:
     * Для запроса первого типа — 1 x
     * Для запроса второго типа — 2
     * Ограничения: 1 ≤ q ≤ 2 ⋅ 1 0 5 1≤q≤2⋅105, ∣ x ∣ ≤ 1 0 9 ∣x∣≤109.
     * Формат выходных данных.
     * Выведите q q строк.
     * Каждая строка должна содержать ответ на соответствующий запрос:
     * максимальный элемент очереди после обработки запроса либо -1, если очередь пуста.
     */
    public static void operationPriorityQue() throws IOException {
        //todo оптимизировать по времени выполнения
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.reverseOrder());
        try (var reader = new BufferedReader(new FileReader("src/main/resources/input.txt"))) {
            reader.readLine();
            while (reader.ready()) {
                var numbers = reader.readLine().split(" ");
                var maxValue = (Integer) 0;

                if (numbers[0].equals("1")) priorityQueue.add(Integer.parseInt(numbers[1]));
                else priorityQueue.poll();

                maxValue = priorityQueue.peek();
                if (maxValue == null) maxValue = -1;
                System.out.println(maxValue);
            }
        }
    }


    /**
     * Изначально у вас есть пустой стек. Далее вам поступает q запросов. Каждый запрос одного из следующих типов:
     * <p>
     * Запрос 1-ого типа: положить число x на вершину стека
     * Запрос 2-ого типа: достать число, лежащее на вершине стека
     * <p>
     * После каждого запроса необходимо вывести число, которое лежит на вершине стека. Если стек пустой, то выведите −1.
     * <p>
     * Также гарантируется, что если вам поступил запрос второго типа, то стек к этому моменту не был пустым.
     * Формат ввода
     * <p>
     * Первая строка содержит единственное число q -- количество запросов.
     * <p>
     * Далее следует q строк. Каждая из этих строк может иметь один из следующих видов:
     * <p>
     * Для запроса первого типа -- "1 x" (без кавычек).
     * Для запросов второго типа -- "2" (без кавычек).
     * <p>
     * Формат вывода
     * <p>
     * Вывод должен состоять из q строк. Каждая строка должна содержать ответ на соответствующий запрос в формате t o p top (где t o p top -- число, которое лежало на вершине стека), либо −1, если стек был пустым.
     * <p>
     * Ввод:
     * 5
     * 1 5
     * 2
     * 1 6
     * 1 7
     * 2
     * Вывод:
     * 5
     * -1
     * 6
     * 7
     * 6
     */
    public static void operationStack() throws IOException {
        Deque<Integer> stack = new ArrayDeque<>();
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        input.removeFirst();
        for (String str : input) {
            var numbers = str.split(" ");
            if (numbers[0].equals("1")) {
                stack.push(Integer.parseInt(numbers[1]));
                System.out.println(stack.peek());
            } else {
                stack.pop();
                if (stack.peek() == null) System.out.println("-1");
                else System.out.println(stack.peek());

            }
        }
    }


    /**
     * Дана последовательность команд, управляющих двусторонней очередью (деком). Необходимо выполнить все команды и после каждой операции выводить состояние дека.
     * Изначально у вас есть пустой дек. Далее вам поступает m m запросов. Каждый запрос одного из следующих типов:
     * Запрос 1-го типа: 1 x — положить число x x в начало дека.
     * Запрос 2-го типа: 2 x — положить число x x в конец дека.
     * Запрос 3-го типа: 3 — удалить число из начала дека.
     * Запрос 4-го типа: 4 — удалить число из конца дека.
     * После каждого запроса необходимо вывести состояние дека в виде двух чисел на краях дека (сначала первый, затем последний).
     * Формат входных данных
     * Первая строка содержит целое число q q — количество запросов.
     * Далее следуют q q строк, каждая из которых описывает один запрос в соответствии с указанными выше правилами.
     * Формат выходных данных.
     * Выведите q q строк. В каждой строке должны быть выведены два числа — элементы на краях дека (сначала первый, затем последний).
     * Если дек пуст, выведите -1.
     * Ввод:
     * 10
     * 1 5
     * 2 7
     * 1 3
     * 4
     * 3
     * 2 8
     * 2 9
     * 3
     * 4
     * 4
     * Вывод:
     * 5 5
     * 5 7
     * 3 7
     * 3 5
     * 5 5
     * 5 8
     * 5 9
     * 8 9
     * 8 8
     * -1
     */


    public static void operationDeque() throws IOException {
        //todo оптимизировать по памяти
        var deque = new ArrayDeque<Integer>();
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            reader.readLine();
            while (reader.ready()) {
                var line = Arrays.stream(reader.readLine().split(" ")).map(Integer::parseInt).toList();
                try {
                    switch (line.getFirst()) {
                        case 1 -> deque.addFirst(line.get(1));
                        case 2 -> deque.addLast(line.get(1));
                        case 3 -> deque.removeFirst();
                        case 4 -> deque.removeLast();
                    }
                    System.out.println(deque.getFirst() + " " + deque.getLast());
                } catch (NoSuchElementException e) {
                    System.out.println("-1");
                }
            }
        }
    }

    /**
     * Изначально у вас есть пустой словарь. Далее вам поступает q q запросов. Каждый запрос одного из следующих типов:
     * Запрос 1-ого типа: поставить в соответствие ключу x x число y y
     * Запрос 2-ого типа: проверить, какое число соответствует ключу x x.
     * Считайте, что изначально каждому ключу соответствует число − 1 −1.
     * Формат ввода
     * Первая строка содержит единственное число q q -- количество запросов.
     * Далее следует q q строк. Каждая из этих строк может иметь один из следующих видов:
     * Для запроса первого типа -- "1 x y" (без кавычек).
     * Для запроса второго типа -- "2 x" (без кавычек).
     * Формат вывода
     * Вывод должен состоять из c o u n t count строк, где c o u n t count -- количество запросов второго типа. Каждая строка должна содержать одно число, которое соответствует ключу.
     * Ввод:
     * 9
     * 1 2 3
     * 2 1
     * 2 2
     * 1 1 4
     * 2 1
     * 2 2
     * 1 2 5
     * 2 1
     * 2 2
     * Вывод:
     * -1
     * 3
     * 4
     * 3
     * 4
     * 5
     */
    public static void operationOfMap() throws IOException {
        var hashMap = new HashMap<Integer, Integer>();
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        input.removeFirst();
        for (String str : input) {
            var numbers = str.split(" ");
            if (numbers[0].equals("1")) {
                hashMap.put(Integer.parseInt(numbers[1]), Integer.parseInt(numbers[2]));
            } else {
                var result = hashMap.getOrDefault(Integer.parseInt(numbers[1]), -1);
                System.out.println(result);
            }
        }
    }


    /**
     * Изначально у вас есть пустое множество. Далее вам поступает q q запросов. Каждый запрос одного из следующих типов:
     * Запрос 1-ого типа: добавить число x x во множество
     * Запрос 2-ого типа: проверить, содержится ли число x x во множестве
     * Формат ввода
     * Первая строка содержит единственное число q q -- количество запросов.
     * Далее следует q q строк. Каждая из этих строк может иметь один из следующих видов:
     * Для запроса первого типа -- "1 x" (без кавычек).
     * Для запроса второго типа -- "2 x" (без кавычек).
     * Формат вывода
     * Вывод должен состоять из c o u n t count строк, где c o u n t count -- количество запросов второго типа. Каждая строка должна содержать одно число:
     * Число 0, если такого числа не было во множестве
     * Число 1, если такое число было во множестве
     * <p>
     * Ввод         Вывод
     * 9            0
     * 2 5          1
     * 1 5          0
     * 2 5          1
     * 1 6          1
     * 1 10
     * 2 7
     * 1 7
     * 2 10
     * 2 7
     */
    public static void operationOfSet() throws IOException {
        var set = new HashSet<Integer>();
        var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
        input.removeFirst();

        for (String str : input) {
            var numbers = str.split(" ");
            if (numbers[0].equals("1")) {
                set.add(Integer.parseInt(numbers[1]));
            } else {
                var result = set.contains(Integer.parseInt(numbers[1])) ? 1 : 0;
                System.out.println(result);
            }
        }


    }


    /**
     * Поработайте с двумя множествами А = {1, 3, 4, 5, 6}, B = {1, 2, 4, 6, 8, 9}. Для данных множеств найдите объединение, пересечение и разность.
     */
    public static void taskOfSetExercise() {
        var setA = new HashSet<>(Set.of(1, 3, 4, 5, 6));
        var setB = new HashSet<>(Set.of(1, 3, 4, 6, 8, 9));


        //объединение
        var setUnion = new HashSet<>(setA);
        setUnion.addAll(setB);
        System.out.println(setUnion);

        //пересечение
        var setIntersection = new HashSet<>(setA);
        setIntersection.retainAll(setB);
        System.out.println(setIntersection);

        //разность
        var setDifference = new HashSet<>(setA);
        setDifference.removeAll(setB);
        System.out.println(setDifference);

    }




}


