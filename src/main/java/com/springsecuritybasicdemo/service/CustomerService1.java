package com.springsecuritybasicdemo.service;

import com.advices.CustomerNotFoundException;

import com.springsecuritybasicdemo.model.Customer;
import com.springsecuritybasicdemo.model.CustomerDetail;
import com.springsecuritybasicdemo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService1 implements UserDetailsService
{

        @Autowired
        CustomerRepository repository;

        // Create
        public Customer addCustomer(Customer customer) {
            return repository.save(customer);
        }

        // Read all
        public Page<Customer> getAllCustomers(Pageable pageable) {
            return repository.findAll(pageable);
        }

        // Read by ID
        public Customer getCustomerById(int id) throws CustomerNotFoundException
        {
            return repository.findById(id).orElse(null);
        }

        // Update
        public Customer updateCustomer(int id, Customer updatedCustomer) throws CustomerNotFoundException
        {
            Customer existing = repository.findById(id).orElse(null);
            if (existing != null) {
                existing.setEmail(updatedCustomer.getEmail());
                existing.setPhone(updatedCustomer.getPhone());
                existing.setActive(updatedCustomer.getActive());
                existing.setFirstname(updatedCustomer.getFirstname());
                existing.setLastname(updatedCustomer.getLastname());
                existing.setRole(updatedCustomer.getRole());
                return repository.save(existing);
            }
            return null;
        }

        // Delete
        public boolean deleteCustomer(int id) throws CustomerNotFoundException
        {
            if (repository.existsById(id)) {
                repository.deleteById(id);
                return true;
            }
            return false;
        }

   public Customer getCustomerByFirstname(String firstname)
    {
        return repository.getCustomerByFirstname(firstname);
    }

    public List<Customer> getCustomerByRoleSortedByFirstname(String role){
            return repository.getCustomerByRoleSortedByFirstname(role);
        }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            try
            {
                Customer customer= repository.getCustomerByEmail(username);
                System.out.println(customer);
                return new CustomerDetail(customer);
            }catch(Exception ex){
                System.out.println("No user found with email " + username);
                throw new UsernameNotFoundException(ex.getMessage());
            }


    }
}


