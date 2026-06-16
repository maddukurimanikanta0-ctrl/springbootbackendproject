package com.klef.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.sdp.entity.Customer;
import com.klef.sdp.service.CustomerService;

@RestController
@RequestMapping("customerapi")
@CrossOrigin ("*") //* means any frontend url
public class CustomerController 
{
	@Autowired
	private CustomerService service;
	
@GetMapping("/")
	public String demo()
	{
		return "Full Stack SDP Project";
		
	}
@GetMapping("/demo")
	public String demo1()
	{
		return" S8 Section DBSEDBD";
	}

	@PostMapping("add")
	public ResponseEntity<String> addcustomer(@RequestBody  Customer c) {
		String output =service.addCustomer(c);
		return ResponseEntity.status(201).body(output); //201 - created
	}
	
	@GetMapping("displayall")
	public ResponseEntity<List<Customer>> displaycustmers()
	{
	 List<Customer> customers = service.displayAllCustomers();
	 return ResponseEntity.status(200).body(customers); //200 - success
	}
	
	@PutMapping("update")
	public ResponseEntity<String> updatecustomer(@RequestBody  Customer c) {
		 String output = service.updateCustomer(c);
		 return ResponseEntity.status(200).body(output);
	}
	
	@GetMapping("display")
	public ResponseEntity<Customer> displaycustomerbyid(@RequestParam int id)
	{
	   Customer c = service.displayCustomerById(id);
	   return ResponseEntity.ok(c);
	}
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deletecustomer(@PathVariable int id)
	{
	   String output = service.deleteCustomer(id);
	   return ResponseEntity.ok(output);
	}
}
