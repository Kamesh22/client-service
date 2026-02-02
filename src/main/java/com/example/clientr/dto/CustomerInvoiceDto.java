package com.example.clientr.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerInvoiceDto {
    private String customerId;
    private String customerName;
    private String customerEmail;
    private String invoiceId;
    private BigDecimal invoiceAmount;
    private String invoiceStatus;
}
