import java.time.LocalDateTime;

public class BankAccount {
    // Поля класса
    private String ownerName;      // имя владельца
    private int balance;           // баланс
    private LocalDateTime openingDate; // дата открытия
    private boolean isBlocked;     // флажок заблокирован ли счет

    /*
            * Конструктор, который принимает только один параметр - имя владельца.
            * Остальные поля инициализируются начальными значениями.
     */
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;  // начальный баланс 0
        this.openingDate = LocalDateTime.now();  // текущая дата и время
        this.isBlocked = false;  // счет не заблокирован по умолчанию
    }

    // Геттеры и сеттеры для всех полей
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getBalance() {
        return balance;
    }

    // Убрали сеттер для баланса, так как изменения должны происходить только через методы
    // public void setBalance(int balance) {
    //     this.balance = balance;
    // }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDateTime openingDate) {
        this.openingDate = openingDate;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    /*
            * Метод для пополнения счета.
            * @param amount сумма для пополнения
     * @return true если операция успешна, false если нет
     */
    public boolean deposit(int amount) {
        // Проверяем, что счет не заблокирован и сумма положительная
        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Ошибка: сумма для пополнения должна быть положительной!");
            return false;
        }

        balance += amount;
        System.out.println("Счет успешно пополнен на " + amount + ". Новый баланс: " + balance);
        return true;
    }
    /*
            * Метод для снятия денег.
            * @param amount сумма для снятия
     * @return true если операция успешна, false если нет
     */
    public boolean withdraw(int amount) {
        // Проверяем, что счет не заблокирован и сумма положительная
        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Ошибка: сумма для снятия должна быть положительной!");
            return false;
        }

        // Проверяем, достаточно ли средств на счете
        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств на счете! Баланс: " + balance + ", запрошено: " + amount);
            return false;
        }

        balance -= amount;
        System.out.println("Со счета снято " + amount + ". Новый баланс: " + balance);
        return true;
    }

    /*
            * Метод для перевода денег на другой счет.
     * @param otherAccount счет получателя
     * @param amount сумма перевода
     * @return true если операция успешна, false если нет
     */
    public boolean transfer(BankAccount otherAccount, int amount) {
        // Проверяем, что счет не заблокирован
        if (isBlocked) {
            System.out.println("Ошибка: ваш счет заблокирован!");
            return false;
        }

        // Проверяем, что счет получателя не заблокирован
        if (otherAccount.isBlocked()) {
            System.out.println("Ошибка: счет получателя заблокирован!");
            return false;
        }

        // Проверяем, что сумма положительная
        if (amount <= 0) {
            System.out.println("Ошибка: сумма перевода должна быть положительной!");
            return false;
        }

        // Проверяем, достаточно ли средств на счете
        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств для перевода! Баланс: " + balance + ", сумма перевода: " + amount);
            return false;
        }

        // Проверяем, что это не перевод самому себе
        if (this == otherAccount) {
            System.out.println("Ошибка: нельзя перевести деньги на тот же счет!");
            return false;
        }

        // Выполняем перевод: снимаем с текущего счета и пополняем другой
        if (this.withdraw(amount)) {
            // Если снятие прошло успешно, пополняем другой счет
            boolean depositSuccess = otherAccount.deposit(amount);
            if (depositSuccess) {
                System.out.println("Перевод успешно выполнен! Перевод: " + amount +
                        " на счет " + otherAccount.getOwnerName());
                return true;
            } else {
                // Если пополнение не удалось, возвращаем деньги
                this.deposit(amount);
                System.out.println("Ошибка при пополнении счета получателя. Операция отменена.");
                return false;
            }
        }

        return false;
    }

    /*
            * Метод для блокировки счета.
            */
    public void blockAccount() {
        isBlocked = true;
        System.out.println("Счет " + ownerName + " заблокирован.");
    }

    /*
            * Метод для разблокировки счета.
            */
    public void unblockAccount() {
        isBlocked = false;
        System.out.println("Счет " + ownerName + " разблокирован.");
    }
    /*
            * Метод для получения информации о счете.
            */
    public void displayAccountInfo() {
        System.out.println("\n=== Информация о счете ===");
        System.out.println("Владелец: " + ownerName);
        System.out.println("Баланс: " + balance);
        System.out.println("Дата открытия: " + openingDate);
        System.out.println("Статус: " + (isBlocked ? "Заблокирован" : "Активен"));
        System.out.println("==========================\n");
    }

    /*
            * Переопределение метода toString() для удобного вывода информации.
            */
    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", isBlocked=" + isBlocked +
                '}';
    }
}
class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса BankAccount ===\n");

        // 1. Создаем счета с помощью конструктора с одним параметром
        System.out.println("1. Создание счетов:");
        BankAccount account1 = new BankAccount("Иван Иванов");
        BankAccount account2 = new BankAccount("Петр Петров");

        account1.displayAccountInfo();
        account2.displayAccountInfo();

        // 2. Тестируем метод deposit()
        System.out.println("2. Тестирование пополнения счета:");
        boolean depositResult1 = account1.deposit(1000);
        System.out.println("Результат пополнения: " + depositResult1);
        account1.displayAccountInfo();

        // Попытка пополнить на отрицательную сумму
        boolean depositResult2 = account1.deposit(-100);
        System.out.println("Результат пополнения отрицательной суммы: " + depositResult2);

        // 3. Тестируем метод withdraw()
        System.out.println("\n3. Тестирование снятия средств:");
        boolean withdrawResult1 = account1.withdraw(300);
        System.out.println("Результат снятия 300: " + withdrawResult1);
        account1.displayAccountInfo();

        // Попытка снять больше, чем есть на счете
        boolean withdrawResult2 = account1.withdraw(800);
        System.out.println("Результат снятия 800 (больше баланса): " + withdrawResult2);

        // Попытка снять отрицательную сумму
        boolean withdrawResult3 = account1.withdraw(-50);
        System.out.println("Результат снятия отрицательной суммы: " + withdrawResult3);

        // 4. Тестируем метод transfer()
        System.out.println("\n4. Тестирование перевода средств:");

        // Пополняем счет для тестирования перевода
        account2.deposit(500);

        System.out.println("Баланс до перевода:");
        System.out.println("Счет 1: " + account1.getBalance());
        System.out.println("Счет 2: " + account2.getBalance());

        // Перевод денег со счета 1 на счет 2
        boolean transferResult1 = account1.transfer(account2, 200);
        System.out.println("Результат перевода 200: " + transferResult1);

        System.out.println("Баланс после перевода:");
        System.out.println("Счет 1: " + account1.getBalance());
        System.out.println("Счет 2: " + account2.getBalance());

        // Попытка перевода больше, чем есть на счете
        boolean transferResult2 = account1.transfer(account2, 1000);
        System.out.println("Результат перевода 1000 (больше баланса): " + transferResult2);

        // Попытка перевода на заблокированный счет
        System.out.println("\n5. Тестирование перевода на заблокированный счет:");
        account2.blockAccount();
        boolean transferResult3 = account1.transfer(account2, 100);
        System.out.println("Результат перевода на заблокированный счет: " + transferResult3);

        // 6. Тестирование перевода с заблокированного счета
        System.out.println("\n6. Тестирование перевода с заблокированного счета:");
        account2.unblockAccount();
        account1.blockAccount();
        boolean transferResult4 = account1.transfer(account2, 100);
        System.out.println("Результат перевода с заблокированного счета: " + transferResult4);
        account1.unblockAccount();

        // 7. Тестирование перевода самому себе
        System.out.println("\n7. Тестирование перевода самому себе:");
        boolean transferResult5 = account1.transfer(account1, 100);
        System.out.println("Результат перевода самому себе: " + transferResult5);

        // 8. Итоговая информация о счетах
        System.out.println("\n8. Итоговая информация о счетах:");
        account1.displayAccountInfo();
        account2.displayAccountInfo();

        // 9. Использование toString()
        System.out.println("\n9. Использование метода toString():");
        System.out.println(account1);
        System.out.println(account2);
    }
}