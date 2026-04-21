import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int capacity = 10;//максимальный вес
        int[] weights = {2, 3, 4, 5};//веса элементов. Всего 4 предмета
        int[] values = {3, 4, 5, 6};//стоимости предметов

        System.out.println("Вместимость рюкзака: " + capacity);
        System.out.println("Веса: " + Arrays.toString(weights));
        System.out.println("Стоимости: " + Arrays.toString(values));
        //вызов метода
        KnapsackResult result = solveKnapsack(weights, values, capacity);

        System.out.println("--Результат--");
        System.out.println("Максимальная стоимость: " + result.maxValue);
        System.out.println("Индексы выбранных предметов: " + Arrays.toString(result.selectedItems));
        System.out.println("Веса выбранных предметов: " + Arrays.toString(result.selectedWeights));
        System.out.println("Стоимости выбранных предметов: " + Arrays.toString(result.selectedValues));
        System.out.println("Общий вес: " + result.totalWeight);
    }

    public static KnapsackResult solveKnapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        // Заполняем таблицу DP
        //внешний цикл по предметам
        for (int i = 1; i <= n; i++) {
            //берём вес текущего элемента
            int currentWeight = weights[i-1];
            //берём стоимость текущего элемента
            int currentValue = values[i-1];
            //внутренний цикл по возможной вместимости рюкзака
            //w - рассматривается текущая вместимость
            for (int w = 0; w <= capacity; w++) {
                if (currentWeight <= w) {
                    //выбирает максимальное значение из двух вариантов
                    dp[i][w] = Math.max(dp[i-1][w], dp[i-1][w - currentWeight] + currentValue);
                } else {
                    //если предмет не помещается, то просто копируем значение из предыдущей строки
                    dp[i][w] = dp[i-1][w];
                }
            }
        }

        // ВЫВОД ТАБЛИЦЫ DP
        System.out.println("Таблица");
        //вызов метода для вывода таблицы
        printDPTable(dp, n, capacity);
        System.out.println();
        //берёт значение из правой нижней ячейки таблицы
        int maxValue = dp[n][capacity];

        // Восстанавливаем набор предметов
        boolean[] taken = new boolean[n];
        //начинаем с максимальной вместимости. Будем собирать таблицу задом наперёд
        int w = capacity;
        for (int i = n; i > 0; i--) {
            //Проверяет, отличается ли значение в текущей строке от предыдущей.
            //Если отличается, значит текущий предмет был взят (добавление предмета увеличило стоимость).
            if (dp[i][w] != dp[i-1][w]) {
                taken[i-1] = true;//отмечаем сто предмет с индексом i-1 был взят
                w -= weights[i-1];//уменьшает оставшуюся вместимость на вес взятого предмета
            }
        }

        // Собираем результат
        int selectedCount = 0;//создаем счётчик и обнуляем его
        for (boolean t : taken) { //проходит по каждому элементу массива taken
            if (t) selectedCount++;//если элемент равен true (предмет взят), увеличивает счётчик на 1.
        }

        int[] selectedItems = new int[selectedCount];
        int[] selectedWeights = new int[selectedCount];
        int[] selectedValues = new int[selectedCount];
        int totalWeight = 0;//общий вес выбранных элементов
        int index = 0;//текущая позиция для заполнения массивов
        //заполнение массивов результатов
        for (int i = 0; i < n; i++) {
            if (taken[i]) { //проверяем был ли взят предмет с индексом i
                selectedItems[index] = i;
                selectedWeights[index] = weights[i];
                selectedValues[index] = values[i];
                totalWeight += weights[i];
                index++;
            }
        }
        //возврат результата
        return new KnapsackResult(maxValue, selectedItems, selectedWeights, selectedValues, totalWeight);
    }

    // Функция для вывода таблицы DP
    public static void printDPTable(int[][] dp, int n, int capacity) {
        // Выводим заголовок столбцов (вместимость от 0 до capacity)
        System.out.print("dp[i][w] | ");
        for (int w = 0; w <= capacity; w++) {
            System.out.printf("%4d ", w);
        }
        System.out.println();

        // Выводим разделительную линию
        System.out.print("---------+-");
        for (int w = 0; w <= capacity; w++) {
            System.out.print("----");
        }
        System.out.println();

        // Выводим каждую строку таблицы
        for (int i = 0; i <= n; i++) {
            System.out.printf("i=%d (%d)  | ", i, i);
            for (int w = 0; w <= capacity; w++) {
                System.out.printf("%4d ", dp[i][w]);
            }
            System.out.println();
        }
    }
}

class KnapsackResult {
    //Объявляет поля (переменные) класса.
    int maxValue; //максимальная стоимость
    int[] selectedItems; //массив индексов выбранных элементов
    int[] selectedWeights; //массив весов выбранных элементов
    int[] selectedValues; //массив стоимостей выбранных элементов
    int totalWeight; //общий вес

    public KnapsackResult(int maxValue, int[] selectedItems, int[] selectedWeights, int[] selectedValues, int totalWeight) {
        //this — ссылка на текущий объект
        this.maxValue = maxValue;
        this.selectedItems = selectedItems;
        this.selectedWeights = selectedWeights;
        this.selectedValues = selectedValues;
        this.totalWeight = totalWeight;
    }
}