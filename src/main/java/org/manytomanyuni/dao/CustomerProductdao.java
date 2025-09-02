package org.manytomanyuni.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.manytomanyuni.dto.Customer;
import org.manytomanyuni.dto.Products;

public class CustomerProductdao {
	  EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
	    EntityManager entityManager = entityManagerFactory.createEntityManager();
	    EntityTransaction entityTransaction =entityManager .getTransaction();
	//save
	public void savecustomers(List<Customer> customerlist) {
		for (Customer customer : customerlist) {
			entityTransaction.begin();
			entityManager.persist(customer);
			entityTransaction.commit();
		        }
	   }
	//update
	public void updateproducts(int cid,String newName,List<Products> products) {
		entityTransaction.begin();
	Customer customer=	entityManager.find(Customer.class, cid);
		if(customer!=null) {
			customer.setName(newName);
			customer.setProducts(products);
			entityManager.merge(customer);
			
		}else {
		System.out.println("customer id"+cid+"not found");
	       }
		entityTransaction.commit();
	}
	 public Customer updateCustomer(int id, String name, String addhress) {
	        Customer customer = entityManager.find(Customer.class, id);
	        if (customer != null) {
	            entityTransaction.begin();
	            customer.setName(name);
	            customer.setAddhress(addhress);
	            entityManager.merge(customer);
	            entityTransaction.commit();
	            return customer;
	        }
	        return null;
	    }
	
	
	 //getting data 
	public List<Customer> getAllCustomers() {
	    Query query = entityManager.createQuery("SELECT c FROM Customer c");
	    List<Customer> customers = query.getResultList();
	    return customers;
	}
	
	//delete
	public void deleteCustomer(int customerId) {
	    entityTransaction.begin();

	    Customer customer = entityManager.find(Customer.class, customerId);

	    if (customer != null) {
	        System.out.println("Customer ID: " + customer.getCid() + ", Name: " + customer.getName());
	        System.out.println("Products associated with this customer:");

	        for (Products product : customer.getProducts()) {
	            System.out.println(" - Product ID: " + product.getId() + ", Name: " + product.getName());
	        }

	        // Clear relationship to avoid constraint issues
	        customer.getProducts().clear();

	        // Now remove the customer
	        entityManager.remove(customer);

	        System.out.println("Customer deleted successfully");
	    } else {
	        System.out.println("Customer not found with ID: " + customerId);
	    }

	    entityTransaction.commit();
	}

	}


