public class TestEmployee {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("นายไก่", 30000);
        Employee emp2 = new ContractEmployee("นายไข่", 160, 200);

        emp1.showSalary();
        emp2.showSalary();
    }
}