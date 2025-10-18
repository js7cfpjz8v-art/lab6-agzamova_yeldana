import java.util.ArrayList;
import java.util.List;

public class MainCustomer {
    public static void main(String[] args) {
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("C1", "Айдана Нурланкызы", "aidana@mail.kz", "87011112233", "Астана", 9500));
        customers.add(new Customer("C2", "Бекзат Сагындыкулы", "bekzat@mail.kz", "87005554433", "Алматы", 21000));
        customers.add(new Customer("C3", "Данияр Ермеков", "daniyar@mail.kz", "87012220011", "Шымкент", 0));
        customers.add(new Customer("C4", "Аружан Куаныш", "aruzhan@mail.kz", "87033334455", "Алматы", 15800));
        CustomerService service = new CustomerServiceImpl();
        service.findCustomersByCity(customers, "Алматы").forEach(System.out::println);
        service.findCustomersBySpendingRange(customers, 5000, 20000).forEach(System.out::println);
        service.findActiveCustomers(customers).forEach(System.out::println);
    }
}
