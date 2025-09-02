package org.jsp.manytomany.controller;

import java.util.ArrayList;
import java.util.List;

import org.manytomanyuni.dao.CustomerProductdao;
import org.manytomanyuni.dto.Customer;
import org.manytomanyuni.dto.Products;

public class Controller {

	public static void main(String[] args) {
	
		Customer customer=new Customer();
		customer.setName("aaa");
		customer.setAddhress("aaddfhg");
		customer.setMno(9768576);
	
		Customer customer1=new Customer();
		customer1.setName("aaa");
		customer1.setAddhress("aaddfhg");
		customer1.setMno(9768576);

		Customer customer2=new Customer();
		customer2.setName("aaa");
		customer2.setAddhress("aaddfhg");
		customer2.setMno(9768576);
		
		List<Customer> customerlist=new ArrayList<>();
		customerlist.add(customer);
		customerlist.add(customer1);
		customerlist.add(customer2);
		
		
		Products product =new Products();
		product.setId(1);
		product.setName("aaa");
		product.setCost(100);
		
		Products product1 =new Products();
		product1.setId(2);
		product1.setName("aaa");
		product1.setCost(100);
		
		Products product2 =new Products();
		product2.setId(3);
		product2.setName("aaa");
		product2.setCost(100);
		
		Products product3 =new Products();
		product2.setId(4);
		product3.setName("aaa");
		product3.setCost(100);
	
		
		
//		List<Products> productlist=new ArrayList<>();
//		
//		productlist.add(product);
//		productlist.add(product1);
//		productlist.add(product2);
//		productlist.add(product3);
		
		
		
//		customer.setProducts(productlist);
//		customer1.setProducts(productlist);
//		customer2.setProducts(productlist);
		
//		CustomerProductdao dao=new CustomerProductdao();
		
//		dao.savecustomers(customerlist);
		
		
		Products product4=new 	Products();
		product4.setId(2);
		product4.setName("hi");
		product4.setCost(5667);
		
		Products product5=new 	Products();
		product5.setId(3);
		product5.setName("hi");
		product5.setCost(5667);
		
		
		List<Products> productlist=new ArrayList<>();
		productlist.add(product4);
		productlist.add(product5);
		
		
		
     CustomerProductdao dao=new CustomerProductdao();
		
//	dao.updateproducts(2, "anil", productlist);
     Customer updated = dao.updateCustomer(1, "aaa", "hyderabad");
     if (updated != null) {
         System.out.println("Customer Updated: " + updated);
     } else {
         System.out.println("Customer not found!");
     }
     
//     for (Customer c : customerlist) {
//    	    System.out.println("Customer ID: " + c.getCid());
//    	    System.out.println("Customer Name: " + c.getName());
//    	    System.out.println("Customer Address: " + c.getAddhress());
//    	    System.out.println("Customer Mobile: " + c.getMno());
//
//    	    if (c.getProducts() != null && !c.getProducts().isEmpty()) {
//    	        for (Products p : c.getProducts()) {
//    	            System.out.println("\tProduct ID: " + p.getId());
//    	            System.out.println("\tProduct Name: " + p.getName());
//    	            System.out.println("\tProduct Cost: " + p.getCost());
//    	        }
//    	    } else {
//    	        System.out.println("\tNo products for this customer");
//    	    }
//    	}
     dao.deleteCustomer(1);

	}

}
