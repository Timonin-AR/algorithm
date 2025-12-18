import static java.lang.IO.println;

void main() throws IOException {
    // findMinFromLeft();
    findLocalMinimum();
}


/**
 * Удаление локальных минимумов
 * Пример:
 * Ввод
 * 6
 * 5 3 1 2 4 6
 * Вывод
 * 5
 * 5 3 2 4 6
 */
static void findLocalMinimum() throws IOException {
    var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
    input.removeFirst();
    var linkedList = new LinkedList<>(Arrays.stream(input.removeFirst().split(" ")).map(Integer::parseInt).toList());
    var it = linkedList.listIterator();
    var strBuilder = new StringBuilder();

    while (it.hasNext()) {
        println("Новая итерация");

        if (it.hasPrevious() && it.hasNext()) {
            println("Условие выполнено");

            var prev = it.previous(); //Берем пред значение
            println("Пред значение " + prev);
            it.next(); //Возвращаем курсор обратно

            var current = it.next(); //Берем текущее значение
            println("Текущее значение " + current);

            var next = 0;
            if (it.hasNext()) {
                next = it.next(); //Берем следующее значение если есть
                it.previous(); //Возвращаем курсор
            } else {
                println("След значения нет, цикл прерывается");
                break;
            }
            println("Следующее значение " + next);


            if (prev > current && current < next) {
                println("Удаляем локальный минимум " + it.previous());
                it.remove();
                it.next(); //Передвигаем курсор на след значение
            }

        } else {
            println("Условие не выполнено");
            it.next();
        }

    }
    strBuilder.append(linkedList.size())
            .append("\n")
            .append(String.join(" ", linkedList.stream().map(String::valueOf).collect(Collectors.joining(" "))));
    println(strBuilder);
}


/**
 * Дан массив a, состоящий из n чисел, и q запросов. Каждый запрос состоит из одного целого числа x i xi​.
 * Найдите и выведите индекс p i pi​, который является первым, самым левым, вхождением числа x i xi​ в массив a a. Если x i xi​ не встречается среди элементов массива, то p i = − 1 pi​=−1.
 * Формат ввода
 * Первая строка содержит два разделенных пробелом числа n и q -- количество чисел в массиве и количество запросов, соответственно.
 * Вторая строка содержит n чисел a i ai​, где a i ai​ -- число на i i-й позиции в массиве a. Числа разделены пробелами.
 * Далее идут q q строк, каждая строка содержит ровно одно число x i xi​ -- очередной запрос.
 * Ограничения: 1 ≤ n , q ≤ 1 0 5 1≤n,q≤105; 1 ≤ a i ≤ 1 0 5 1≤ai​≤105 для всех 1 ≤ i ≤ n 1≤i≤n; 1 ≤ x i ≤ 1 0 5 1≤xi​≤105 для всех 1 ≤ i ≤ q 1≤i≤q.
 * Формат вывода
 * Выведите q чисел p i pi​.
 * ВВод:
 * 5 4
 * 4 2 1 5 2
 * 1
 * 2
 * 4
 * 6
 * Вывод:
 * 3
 * 2
 * 1
 * -1
 */
public static void findFirstLeftIndexOfNumber() throws IOException {
    var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
    input.removeFirst();
    var linkedList = new LinkedList<>(Arrays.stream(input.removeFirst().split(" ")).map(Integer::parseInt).toList());
    var operations = input.stream().map(Integer::parseInt).toList();
    var index = 1;
    var strBuilder = new StringBuilder();
    var map = new HashMap<Integer, Integer>();
    for (Integer elemOfList : linkedList) {
        map.putIfAbsent(elemOfList, index);
        index++;
    }
    for (Integer number : operations) {
        if (map.containsKey(number)) {
            strBuilder.append(map.get(number)).append("\n");
        } else {
            strBuilder.append(-1).append("\n");
        }
    }
    println(strBuilder);
}


/**
 * Дан массив a a, состоящий из n n чисел.
 * Для каждой позиции i i (1 ≤ i ≤ n 1≤i≤n) вычислите величину b i = m i n ( a [ 1 ] , a [ 2 ] , … , a [ i ] ) bi​=min(a[1],a[2],…,a[i]).
 * Формат ввода
 * Первая строка содержит единственное число n n -- количество чисел в массиве.
 * Вторая строка содержит n n чисел a i ai​ , где a i ai​ -- число на i i-й позиции в массиве a a. Числа разделены пробелами.
 * Ограничения: 1 ≤ n ≤ 1 0 5 1≤n≤105; 1 ≤ a i ≤ 1 0 5 1≤ai​≤105 для всех 1 ≤ i ≤ n 1≤i≤n.
 * Формат вывода
 * Выведите n, разделенных пробелами, чисел b i bi​.
 * Ввод
 * 5
 * 5 2 3 4 1
 * Вывод
 * 5 2 2 2 1
 */
public static void findMinFromLeft() throws IOException {
    var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
    input.removeFirst();
    var linkedList = new LinkedList<>(Arrays.stream(input.getFirst().split(" ")).map(e -> (Integer) Integer.parseInt(e)).toList());
    var leftMin = linkedList.getFirst();
    var strBuilder = new StringBuilder();

    for (Integer element : linkedList) {
        if (leftMin > element) leftMin = element;
        strBuilder.append(leftMin).append(" ");
    }
    IO.print(strBuilder.toString().trim());
}


/**
 * Изначально у вас есть пустой список. Далее вам поступает q q запросов. Каждый запрос одного из следующих типов:
 * <p>
 * Запрос 1-ого типа: добавить число y y после x x-ого числа в списке. Если x = 0 x=0, то нужно сделать число y y новым началом списка
 * Запрос 2-ого типа: вывести число, которое находится на позиции x x в списке.
 * Запрос 3-его типа: удалить число, которое находится на позиции x x в списке.
 * После каждого запроса второго типа необходимо вывести число, являющееся ответом. Гарантируется, что в списке в этот момент находилось хотя бы x x элементов.
 * Также гарантируется, что если вам поступил запрос первого или третьего типа, то список к этому моменту содержал хотя бы x x элементов.
 * Формат ввода
 * Первая строка содержит единственное число q q - количество запросов.
 * Далее следует q q строк. Каждая из этих строк может иметь один из следующих видов:
 * Для запроса первого типа - "1 x y" (без кавычек)
 * Для запросов второго типа - "2 x" (без кавычек)
 * Для запросов третьего типа - "3 x" (без кавычек)
 * Формат вывода
 * Вывод должен состоять из c o u n t count строк, где c o u n t count - количество запросов второго типа. Каждая строка должна содержать ответ на соответствующий запрос в формате v a l u e value (где v a l u e value - число, которое находится на позиции x x).
 *
 * @throws IOException
 */

public static void taskOfLinkedList() throws IOException {
    LinkedList<Integer> list = new LinkedList<>();
    var input = Files.readAllLines(Path.of("src/main/resources/input.txt"));
    input.removeFirst();

    for (String str : input) {
        var numbers = Arrays.stream(str.split(" ")).toList();
        switch (numbers.getFirst()) {
            case "1" -> {
                var x = Integer.parseInt(numbers.get(1));
                var y = Integer.parseInt(numbers.get(2));
                if (x == 0) {
                    list.addFirst(Integer.valueOf(y));
                } else list.add(x, Integer.valueOf(y));
            }
            case "2" -> {
                var x = Integer.parseInt(numbers.get(1));
                println(list.get(x - 1));
            }
            case "3" -> {
                var x = Integer.parseInt(numbers.get(1));
                list.remove(x - 1);
            }

        }
    }
}
