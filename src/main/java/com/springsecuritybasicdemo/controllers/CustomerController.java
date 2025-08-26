package com.springsecuritybasicdemo.controllers;

import com.advices.CustomerNotFoundException;

import com.springsecuritybasicdemo.model.Customer;
import com.springsecuritybasicdemo.service.CustomerService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("customer")
public class CustomerController {

    @Autowired
    CustomerService1 customerService;


    @GetMapping("getcustomers")
    @Secured("USER")
    public Page<Customer> getCustomers() {
        Sort sort =  Sort.by("id").ascending() ;
      Pageable   pageable = PageRequest.of(0, 10);
      Page<Customer> lc=  customerService.getAllCustomers(pageable);

        return lc;
    }
    @GetMapping("getcustomerbyemail/{username}")
    public UserDetails loadUserByUsername(@PathVariable String username){
       return customerService.loadUserByUsername(username);
    }

    @PostMapping("addcustomer")
    @Secured("USER")
    public Customer createCustomer(@RequestBody Customer customer) {
        Customer customer1= customerService.addCustomer(customer);
        return customer1;
    }

    @PutMapping("updatecustomer/{id}")
    @Secured("USER")
    public Customer updateCustomer(@PathVariable int id,@RequestBody  Customer customer) throws CustomerNotFoundException {
       return customerService.updateCustomer(id,customer);
    }

    @DeleteMapping("deletecustomer/{id}")
    @Secured("USER")
    public boolean deleteCustomer(@PathVariable int id) throws CustomerNotFoundException {

        return customerService.deleteCustomer(id);
    }
    @GetMapping("getcustomerbyfirstname/{firstname}")
    public Customer getCustomerByFirstname(@PathVariable String firstname)
    {
        return customerService.getCustomerByFirstname(firstname);
    }

    @GetMapping("getcustomerbyrole/{role}")
    public List<Customer> getCustomerByRoleSortedByFirstname(@PathVariable String role)
    {
        return customerService.getCustomerByRoleSortedByFirstname(role);
    }


}
