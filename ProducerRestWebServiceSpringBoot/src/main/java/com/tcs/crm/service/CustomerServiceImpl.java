package com.tcs.crm.service;

import com.tcs.crm.dto.CustomerDTO;
import com.tcs.crm.entity.Customer;
import com.tcs.crm.exception.CEAException;
import com.tcs.crm.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service(value = "customerService")
@Transactional
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Override
    public CustomerDTO getCustomer(Integer customerId) throws CEAException {
        Optional<Customer> optional = customerRepository.findById(customerId);
        Customer customer = optional.orElseThrow(() -> new CEAException("Service.CUSTOMER_NOT_FOUND"));
        CustomerDTO customer2 = new CustomerDTO();
        customer2.setCustomerId(customer.getCustomerId());
        customer2.setDateOfBirth(customer.getDateOfBirth());
        customer2.setEmailId(customer.getEmailId());
        customer2.setName(customer.getName());
        return customer2;
    }
    @Override
    public List<CustomerDTO> getAllCustomers() throws CEAException {
        Iterable<Customer> customers = customerRepository.findAll();
        List<CustomerDTO> customers2 = new ArrayList<>();
        customers.forEach(customer -> {
            CustomerDTO cust = new CustomerDTO();
            cust.setCustomerId(customer.getCustomerId());
            cust.setDateOfBirth(customer.getDateOfBirth());
            cust.setEmailId(customer.getEmailId());
            cust.setName(customer.getName());
            customers2.add(cust);
        });
        if (customers2.isEmpty())
            throw new CEAException("Service.CUSTOMERS_NOT_FOUND");
        return customers2;
    }
}
