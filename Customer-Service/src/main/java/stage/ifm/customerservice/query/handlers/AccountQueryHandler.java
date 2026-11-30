package stage.ifm.customerservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import stage.ifm.customerservice.query.entities.Customer;
import stage.ifm.customerservice.query.queries.GetAllCustomersQuery;
import stage.ifm.customerservice.query.repositories.CustomerRepository;

import java.util.List;

@Component
public class AccountQueryHandler {
    private CustomerRepository customerRepository;

    public AccountQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query){
        return customerRepository.findAll();
    }


}
