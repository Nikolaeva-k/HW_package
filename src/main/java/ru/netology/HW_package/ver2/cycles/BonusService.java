package ru.netology.HW_package.ver2.cycles;

public class BonusService {
    public int calculateVacationMonths(int income, int expenses, int threshold) {

        int vacationMonths = 0;
        int balance = 0;

        for (int month = 1; month <= 12; month++) {
            if (balance >= threshold) {
                balance = balance - expenses;
                balance = balance / 3;
                vacationMonths++;
            } else {
                balance = balance + income;
                balance = balance - expenses;
            }
        }
        return vacationMonths;
    }


}
