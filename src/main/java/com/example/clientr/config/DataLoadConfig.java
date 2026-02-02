package com.example.clientr.config;

import com.example.clientr.entity.Customer;
import com.example.clientr.entity.Invoice;
import com.example.clientr.repository.CustomerRepository;
import com.example.clientr.repository.InvoiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoadConfig {

    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepo, InvoiceRepository invoiceRepo) {
        return args -> {
            // Load customers
            customerRepo.save(new Customer("C001", "Rahul", "rahul@example.com", "Bengaluru"));
            customerRepo.save(new Customer("C002", "Ananya", "ananya@example.com", "Chennai"));
            customerRepo.save(new Customer("C003", "Suresh", "suresh@example.com", "Mumbai"));
            customerRepo.save(new Customer("C004", "Priya", "priya@example.com", "Bengaluru"));

            // Load invoices
            invoiceRepo.save(new Invoice("INV001", "Rahul", new BigDecimal("50000"), "PAID"));
            invoiceRepo.save(new Invoice("INV002", "Ananya", new BigDecimal("75000"), "PENDING"));
            invoiceRepo.save(new Invoice("INV003", "Suresh", new BigDecimal("120000"), "PAID"));
            invoiceRepo.save(new Invoice("INV004", "Priya", new BigDecimal("35000"), "PENDING"));
        };
    }
}
