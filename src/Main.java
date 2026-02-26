import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Object> firstTaskList = List.of(0, 3, 345, 0, 5, 4, 5, 345, 72);
        System.out.println(getUniqueElements(firstTaskList));

        List<Integer> arraylist = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        addMillionElements(linkedList);
        getRandomItemByIndexManyTimes(linkedList);
        addMillionElements(arraylist);
        getRandomItemByIndexManyTimes(arraylist);

        List<Integer> list1 = List.of(1, 2, 3, 4);
        List<Integer> list2 = List.of(3, 4, 5, 6);
        System.out.println(getIntersection(list1, list2));

        String testString = "breathe";
        String testString2 = "breath";
        System.out.println(isEachSymbolUnique(testString));
        System.out.println(isEachSymbolUnique(testString2));

        doFifthTask();
    }

    public static List<Integer> getIntersection(List<Integer> list1, List<Integer> list2) {
        List<Integer> intersection = new ArrayList<>();
        for (Integer value : list1) {
            if (list2.contains(value)) {
                intersection.add(value);
            }
        }
        return intersection;
    }

    public static List<Object> getUniqueElements(List<Object> list) {
        List<Object> uniqueItems = new ArrayList<>();
        for (Object objects : list) {
            if (!uniqueItems.contains(objects)) {
                uniqueItems.add(objects);
            }
        }
        return uniqueItems;
    }

    public static boolean isEachSymbolUnique(String string) {
        Set<Character> symbols = new HashSet<>();
        string = string.toLowerCase();
        for (int i = 0; i < string.length(); i++) {
            if (!symbols.add(string.charAt(i))) {
                System.out.println(string.charAt(i));
                return false;
            }
        }
        return true;
    }

    public static void doFifthTask() {
        HashMap<Integer, Integer> integerHashMap = new HashMap<>();
        List<Integer> integerList = List.of(1, 4, 6, 3, 7, 5, 5, 4, 6, 8, 5, 3, 5, 1, 5, 4);
        for (int key : integerList) {
            if (!integerHashMap.containsKey(key)) {
                integerHashMap.put(key, 1);
                continue;
            }
            integerHashMap.replace(key, integerHashMap.get(key) + 1);
        }
        for (int i = 0; i < 3; i++) {
            int keyOfMaxValue = integerList.getFirst();
            for (int key : integerHashMap.keySet()) {
                if (integerHashMap.get(keyOfMaxValue) < integerHashMap.get(key)) {
                    keyOfMaxValue = key;
                }
            }
            System.out.print(keyOfMaxValue + " встретилось " + integerHashMap.get(keyOfMaxValue) + " раз(а), ");
            integerHashMap.remove(keyOfMaxValue);
        }
    }

    public static void addMillionElements(List<Integer> list) {
        long currentTime = System.currentTimeMillis();
        for (int i = 0; i < 1_000_000; i++) {
            list.add(i);
        }
        System.out.println("Добавление элементов в " + list.getClass() + " заняло " + ((double)(System.currentTimeMillis() - currentTime) / 1000) + "c");
    }

    public static void getRandomItemByIndexManyTimes(List<Integer> list) {
        long currentTime = System.currentTimeMillis();
        for (int i = 0; i < 100_000; i++) {
            int randIndex = (int)(Math.random() * list.size());
            list.get(randIndex);
        }
        System.out.println("Получение элементов из " + list.getClass() + " заняло " + ((double)(System.currentTimeMillis() - currentTime) / 1000) + "c");
        /*
        Добавление элементов в class java.util.LinkedList заняло 0.011c
        Получение элементов из class java.util.LinkedList заняло 43.355c
        Добавление элементов в class java.util.ArrayList заняло 0.063c
        Получение элементов из class java.util.ArrayList заняло 0.005c

        Получение элементов по индексу в LinkedList занимает значительно больше времени,
        потому что лист устроен таким образом,
        что в каждом узле хранятся: значение элемента; ссылка на предыдущий узел; ссылка на следующий узел.
        Это значит, что для получения элемента с конкретным индексом необходимо итерироваться по всему
        листу, пока не будет достигнут нужный индекс. Таким образом, сложность алгоритма получения элемента
        по индексу в LinkedList это O(n), в то время как для ArrayList сложность этой операции равняется O(1), так как
        значение можно получить по сдвигу, потому что известен адрес массива, размер ячейки и номер элемента.

        Добавление элементов в ArrayList занимает больше времени, чем в LinkedList, потому что при расширении массива нужно
        создавать новый и перезаписывать в него элементы, хотя этих операций не так много, потому что размер увеличивается с запасом (в полтора раза).
        В то же время в LinkedList просто создаётся нода для нового элемента.*/
    }
}
