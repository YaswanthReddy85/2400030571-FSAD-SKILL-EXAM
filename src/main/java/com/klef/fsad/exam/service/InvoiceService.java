package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InvoiceService {
    
    @Autowired
    private InvoiceRepository invoiceRepository;
    
    // Add Invoice
    public Invoice addInvoice(Invoice invoice) {
        if (invoice.getInvoiceId() == null || invoice.getInvoiceId().isEmpty()) {
            throw new IllegalArgumentException("Invoice ID is mandatory");
        }
        return invoiceRepository.save(invoice);
    }
    
    // Get Invoice by ID
    public Optional<Invoice> getInvoiceById(String invoiceId) {
        return invoiceRepository.findById(invoiceId);
    }
    
    // Get all invoices
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
    
    // Get invoices by status
    public List<Invoice> getInvoicesByStatus(String status) {
        return invoiceRepository.findByStatus(status);
    }
    
    // Get invoices by customer name
    public List<Invoice> getInvoicesByCustomer(String customerName) {
        return invoiceRepository.findByCustomerName(customerName);
    }
    
    // Update Invoice
    public Invoice updateInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
    
    // Delete Invoice
    public void deleteInvoice(String invoiceId) {
        invoiceRepository.deleteById(invoiceId);
    }
}
