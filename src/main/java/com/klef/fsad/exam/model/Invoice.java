package com.klef.fsad.exam.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "invoices")
public class Invoice {
    
    @Id
    @Column(name = "invoice_id")
    private String invoiceId;
    
    @Column(name = "invoice_name")
    private String invoiceName;
    
    @Column(name = "invoice_date")
    private LocalDate invoiceDate;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "amount")
    private Double amount;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "customer_name")
    private String customerName;
    
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    // Constructors
    public Invoice() {}
    
    public Invoice(String invoiceId, String invoiceName, LocalDate invoiceDate, 
                   String status, Double amount) {
        this.invoiceId = invoiceId;
        this.invoiceName = invoiceName;
        this.invoiceDate = invoiceDate;
        this.status = status;
        this.amount = amount;
    }
    
    // Getters and Setters
    public String getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public String getInvoiceName() {
        return invoiceName;
    }
    
    public void setInvoiceName(String invoiceName) {
        this.invoiceName = invoiceName;
    }
    
    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }
    
    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Double getAmount() {
        return amount;
    }
    
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId='" + invoiceId + '\'' +
                ", invoiceName='" + invoiceName + '\'' +
                ", invoiceDate=" + invoiceDate +
                ", status='" + status + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", customerName='" + customerName + '\'' +
                ", dueDate=" + dueDate +
                '}';
    }
}
