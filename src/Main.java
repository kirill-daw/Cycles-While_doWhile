public class Main {
    public static void main(String[] args) {
        System.out.println("ЗАДАНИЕ 1:");
        task1();

        System.out.println("\nЗАДАНИЕ 2:");
        task2();

        System.out.println("\nЗАДАНИЕ 3:");
        task3();

        System.out.println("\nЗАДАНИЕ 4:");
        task4();

        System.out.println("\nЗАДАНИЕ 5:");
        task5();
    }

    public static void task1() {
        int firstFriday = 2;

        for (int date = firstFriday; date <= 31; date += 7) {
            System.out.println("Сегодня пятница, " + date + "-е число. Необходимо подготовить отчет");
        }
    }

    public static void task2() {
        final int MARATHON_DISTANCE = 42195;
        final int STEP = 500;

        System.out.println("Версия с do-while");
        int distance = 0;
        do {
            int remaining = MARATHON_DISTANCE - distance;
            System.out.println("Держитесь! Осталось " + remaining + " метров");
            distance += STEP;
        } while (distance < MARATHON_DISTANCE);

        System.out.println("\nВерсия с for");
        for (int dist = 0; dist < MARATHON_DISTANCE; dist += STEP) {
            int remaining = MARATHON_DISTANCE - dist;
            System.out.println("Держитесь! Осталось " + remaining + " метров");
        }
    }

    public static void task3() {
        final int DAILY_COST = 100;
        int budget = 1500;

        System.out.println("Бюджет: " + budget + " ₽");

        System.out.println("Версия с while");
        int day = 1;
        int remainingBudget = budget;
        int paidDays = 0;

        while (remainingBudget > 0) {
            if (day % 5 == 0) {
                day++;
                continue;
            }
            remainingBudget -= DAILY_COST;
            paidDays++;
            day++;
        }
        System.out.println("Количество дней: " + paidDays);

        System.out.println("\nВерсия с for");
        int daysCount = 0;
        remainingBudget = budget;

        for (int d = 1; remainingBudget > 0; d++) {
            if (d % 5 == 0) {
                continue;
            }
            remainingBudget -= DAILY_COST;
            daysCount++;
        }
        System.out.println("Количество дней: " + daysCount);
    }

    public static void task4() {
        final int MONTHLY_DEPOSIT = 15000;
        final double ANNUAL_INTEREST_RATE = 0.07;
        final long TARGET = 12000000;

        int month = 0;
        double total = 0;

        while (true) {
            month++;
            total += MONTHLY_DEPOSIT;

            if (month % 6 == 0) {
                total *= (1 + ANNUAL_INTEREST_RATE);
                System.out.println("Месяц " + month +
                        ", сумма: " + String.format("%.2f", total) + " ₽ (с процентами)");
            } else {
                System.out.println("Месяц " + month +
                        ", сумма: " + String.format("%.2f", total) + " ₽");
            }

            if (total >= TARGET) {
                break;
            }
        }

        System.out.println("\nЦель достигнута за " + month + " месяцев!");
        System.out.println("Итоговая сумма: " + String.format("%.2f", total) + " ₽");
    }

    public static void task5() {
        final int CHARGE_RATE = 2;
        final int OVERHEAT_INTERVAL = 10;
        final int OVERHEAT_DURATION = 2;
        final int MAX_OVERHEATS = 3;

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats < MAX_OVERHEATS) {
            minute++;

            if (minute % OVERHEAT_INTERVAL == 0) {
                overheats++;
                System.out.println("Перегрев! Текущий заряд: " + charge + "%");

                if (minute % (OVERHEAT_INTERVAL + OVERHEAT_DURATION) == 0) {
                    minute += 2;
                    System.out.println("Зарядка приостановлена на 2 минуты");
                }

                if (overheats >= MAX_OVERHEATS) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                continue;
            }

            charge += CHARGE_RATE;
            if (charge > 100) {
                charge = 100;
            }
        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }
}