package org.manytomanyuni.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Customer {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int cid;
private String name;
private String addhress;
private int mno;
@ManyToMany(cascade = CascadeType.ALL)
List<Products> products;

public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddhress() {
	return addhress;
}
public void setAddhress(String addhress) {
	this.addhress = addhress;
}
public int getMno() {
	return mno;
}
public void setMno(int mno) {
	this.mno = mno;
}
public List<Products> getProducts() {
	return products;
}
public void setProducts(List<Products> products) {
	this.products = products;
}
@Override
public String toString() {
	return "Customer [cid=" + cid + ", name=" + name + ", addhress=" + addhress + ", mno=" + mno + ", products="
			+ products + "]";
}
public void setEmail(String email) {
	// TODO Auto-generated method stub
	
}

}
