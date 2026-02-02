package com.example.clientr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.clientr.entity.Invoice;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, String> {
}
