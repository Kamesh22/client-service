package com.example.clientr.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.clientr.dto.CustomerInvoiceDto;
import com.example.clientr.entity.Customer;
import com.example.clientr.entity.Invoice;
import com.example.clientr.repository.CustomerRepository;
import com.example.clientr.repository.InvoiceRepository;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/client")
public class ClientController {

    private final CustomerRepository customerRepository;
    private final InvoiceRepository invoiceRepository;

    public ClientController(CustomerRepository customerRepository, InvoiceRepository invoiceRepository) {
        this.customerRepository = customerRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @GetMapping("/invoice/{invoiceId}")
    public Mono<CustomerInvoiceDto> getCustomerInvoice(@PathVariable String invoiceId) {

        return Mono.fromCallable(() -> invoiceRepository.findById(invoiceId))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optionalInvoice ->
                        optionalInvoice
                                .map(this::fetchCustomerAndCombine)
                                .orElseGet(Mono::empty)
                );
    }

    private Mono<CustomerInvoiceDto> fetchCustomerAndCombine(Invoice invoice) {

        return Mono.fromCallable(() ->
                        customerRepository.findByName(invoice.getCustomerName())
                )
                .subscribeOn(Schedulers.boundedElastic())
                .map(optionalCustomer ->
                        combineResponses(invoice, optionalCustomer.orElse(null))
                );
    }


    private CustomerInvoiceDto combineResponses(Invoice invoice, Customer customer) {
        return new CustomerInvoiceDto(
                customer != null ? customer.getId() : null,
                customer != null ? customer.getName() : invoice.getCustomerName(),
                customer != null ? customer.getEmail() : null,
                invoice.getId(),
                invoice.getAmount(),
                invoice.getStatus()
        );
    }
}

