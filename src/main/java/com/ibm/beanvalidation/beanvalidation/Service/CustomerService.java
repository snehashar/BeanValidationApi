package com.ibm.beanvalidation.beanvalidation.Service;

import com.ibm.beanvalidation.beanvalidation.dto.CustomerDTO;
import com.ibm.beanvalidation.beanvalidation.Exception.CEAException;

import java.util.List;

public interface CustomerService {

    Integer addCustomer(CustomerDTO customerDTO) throws CEAException;

    CustomerDTO getCustomer(Integer customerId) throws CEAException;

    void updateCustomer(Integer customerId, String emailId)
            throws CEAException;

    void deleteCustomer(Integer customerId)
            throws CEAException;

    List<CustomerDTO> getAllCustomers()
            throws CEAException;
}