package com.ibm.beanvalidation.beanvalidation.controller;

import com.ibm.beanvalidation.beanvalidation.dto.CustomerDTO;
import com.ibm.beanvalidation.beanvalidation.Service.CustomerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cea")
@Validated
public class CustomerAPI {

    @Autowired
    private CustomerService customerService;


    // Get all customers
    @GetMapping("/customers")
    public ResponseEntity<List<CustomerDTO>> getAllCustomerDetails()
            throws Exception {

        List<CustomerDTO> customerList =
                customerService.getAllCustomers();

        return new ResponseEntity<>(
                customerList,
                HttpStatus.OK
        );
    }


    // Get customer by ID
    @GetMapping("/customers/{customerId}")
    public ResponseEntity<CustomerDTO> getCustomerDetails(

            @PathVariable
            @Min(
                    value = 1,
                    message = "Customer id should be between 1 and 4"
            )
            @Max(
                    value = 4,
                    message = "Customer id should be between 1 and 4"
            )
            Integer customerId

    ) throws Exception {

        CustomerDTO customerDTO =
                customerService.getCustomer(customerId);

        return new ResponseEntity<>(
                customerDTO,
                HttpStatus.OK
        );
    }


    // Add customer
    @PostMapping("/customers")
    public ResponseEntity<String> addCustomer(
            @Valid @RequestBody CustomerDTO customerDTO
    ) throws Exception {

        Integer customerId =
                customerService.addCustomer(customerDTO);

        return new ResponseEntity<>(
                "Customer added successfully with customer id : "
                        + customerId,
                HttpStatus.CREATED
        );
    }


    // Update customer email
    @PutMapping("/customers/{customerId}")
    public ResponseEntity<String> updateCustomer(
            @PathVariable Integer customerId,
            @RequestBody CustomerDTO customer
    ) throws Exception {

        customerService.updateCustomer(
                customerId,
                customer.getEmailId()
        );

        return new ResponseEntity<>(
                "Customer emailid successfully updated.",
                HttpStatus.OK
        );
    }


    // Delete customer
    @DeleteMapping("/customers/{customerId}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable Integer customerId
    ) throws Exception {

        customerService.deleteCustomer(customerId);

        return new ResponseEntity<>(
                "Customer details deleted successfully.",
                HttpStatus.OK
        );
    }
}