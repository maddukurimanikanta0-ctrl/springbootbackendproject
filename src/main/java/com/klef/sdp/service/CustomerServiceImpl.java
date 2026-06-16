package com.klef.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.sdp.entity.Customer;
import com.klef.sdp.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService
{
 @Autowired
 private CustomerRepository repo;

 @Override
 public String addCustomer(Customer c) 
 {
    repo.save(c); //saving the object
    return "Customer Added Successfully";
 }

 @Override
 public String deleteCustomer(int id) 
 {
   Optional<Customer> optional = repo.findById(id);
   if(optional.isPresent())
   {
    Customer customer = optional.get();
    repo.delete(customer);
    return "Customer Deleted Successfully";
   }
   else
   {
    return "Customer ID Not Found";
   }
 }

 @Override
 public String updateCustomer(Customer c) 
 {
   Optional<Customer> optional = repo.findById(c.getId());
   if(optional.isPresent())
   {
    Customer customer = optional.get();
    customer.setName(c.getName());
    customer.setSalary(c.getSalary());
    customer.setContact(c.getContact());
    
    repo.save(customer);
    
    return "Customer Updated Successfully";
   }
   else
   {
    return "Customer ID Not Found";
   }
 }

 @Override
 public Customer displayCustomerById(int id) 
 {
  return repo.findById(id).get();
  // optional class - It is a container, we can whether object is present or not
 }

 public List<Customer> displayAllCustomers() 
 {
  return repo.findAll();
 }


}