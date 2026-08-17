package com.wipro.ecms;

import com.wipro.ecms.dto.CustomerDTO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class ConsumerRestWebServiceSpringBootApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerRestWebServiceSpringBootApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        //Integer customerId=2;
        //getCustomerDetails(customerId);
        List<CustomerDTO> listDTOs = getAllCustomers();
        System.out.println(listDTOs);
    }
    public void getCustomerDetails(Integer customerId) {
        String url = "http://localhost:8095/ceabank/customers/{customerId}";
        RestTemplate restTemplate = new RestTemplate();
        CustomerDTO customerDTO = restTemplate.getForObject(url, CustomerDTO.class, customerId);
        System.out.println(customerDTO);
    }

    public List<CustomerDTO> getAllCustomers() {
        String url = "http://localhost:8095/ceabank/customers";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<CustomerDTO[]> response = restTemplate.getForEntity(url, CustomerDTO[].class);
        return Arrays.asList(response.getBody());
    }

}
