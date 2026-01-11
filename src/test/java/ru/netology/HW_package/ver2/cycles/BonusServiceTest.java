package ru.netology.HW_package.ver2.cycles;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BonusServiceTest {

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/Bonus.csv")
    public void monthVacation(int expected, int income, int expenses, int threshold) {
        BonusService service = new BonusService();
        int result = service.calculateVacationMonths(income, expenses, threshold);

       assertEquals(expected, result);

    }
}

