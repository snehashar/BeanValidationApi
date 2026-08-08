package com.ibm.beanvalidation.beanvalidation.Repository;

import com.ibm.beanvalidation.beanvalidation.Entity.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends CrudRepository<Customer, Integer> {

}