public class SalaryService {

    public double calculateNetSalary(double salary) {

        double taxRate = TaxService.getTaxRate();

        double tax = salary * taxRate / 100;

        return salary - tax;
    }
}
