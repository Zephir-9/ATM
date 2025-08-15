package Service;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Банкомат.
 * Инициализируется набором купюр и умеет выдавать купюры для заданной суммы, либо отвечать отказом.
 * При выдаче купюры списываются с баланса банкомата.
 * Допустимые номиналы: 50₽, 100₽, 500₽, 1000₽, 5000₽.
 *
 * Другие валюты и номиналы должны легко добавляться разработчиками в будущем.
 * Многопоточные сценарии могут быть добавлены позже (например резервирование).
 */
@Service
public class ATM {
    private Map<Integer, Integer> banknotesTmp;
    private Map<Integer, Integer> banknotes = new TreeMap<>(Comparator.reverseOrder());
    public ATM() {
        banknotesTmp = new HashMap<>();
        addBanknotes(5000, 10);
        addBanknotes(1000, 10);
        addBanknotes(500, 10);
        addBanknotes(100, 10);
        addBanknotes(50, 10);
        banknotes.putAll(banknotesTmp);
    }

    public void addBanknotes(int denomination, int count) {
        banknotesTmp.put(denomination, banknotesTmp.getOrDefault(denomination, 0) + count);
    }
    // место для функции снятия
    public boolean withdraw(int amount) {
        Map<Integer, Integer> result = new TreeMap<>(Comparator.reverseOrder());
        int remainingAmount = amount;

        for (Map.Entry<Integer, Integer> entry : banknotes.entrySet()) {
            int denomination = entry.getKey();
            int availableCount = entry.getValue();

            int numOfNotes = Math.min(remainingAmount / denomination, availableCount);
            if (numOfNotes > 0) {
                result.put(denomination, numOfNotes);
                remainingAmount -= denomination * numOfNotes;
            }
            if (remainingAmount == 0) break;
        }
        if (remainingAmount > 0) {
            System.out.println("Невозможно выдать запрашиваемую сумму: " + amount + "₽");
            return false;
        }
        for (Map.Entry<Integer, Integer> entry : result.entrySet()) {
            int denomination = entry.getKey();
            int count = entry.getValue();
            banknotes.put(denomination, banknotes.get(denomination) - count);
        }
        System.out.println("Выдано: ");
        result.forEach((denomination, count) -> System.out.println(denomination + "₽ x " + count));
        return true;
    }
}
