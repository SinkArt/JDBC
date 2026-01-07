package app;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("Додаємо нового");
        dao.addEmployee(new Employee("Степан", 24, "Java Dev", 1500.0f));

        System.out.println("\nСписок всіх");
        dao.getAllEmployees().forEach(System.out::println);

        // 3. Оновлення (наприклад, ID = 1)
        System.out.println("\nОновлюємо дані з ID 1");
        dao.updateEmployee(new Employee(1, "Олександр (Оновлено)", 26, "Middle Dev", 2200.0f));

        System.out.println("\nВидаляємо з ID 5");
        dao.deleteEmployee(5);

        System.out.println("\nФінальний список");
        dao.getAllEmployees().forEach(System.out::println);
    }
}