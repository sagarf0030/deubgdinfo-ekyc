package com.example.model;

import java.io.Serializable;
import java.util.Date;

public class ExpenseModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String item;
	Integer amount;
	String category;
	String location;
	Date time;
	public ExpenseModel(String item, Integer amount, String category, String location, Date time) {
		super();
		this.item = item;
		this.amount = amount;
		this.category = category;
		this.location = location;
		this.time = time;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public Integer getAmount() {
		return amount;
	}
	public void setAmount(Integer amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Date getTime() {
		return time;
	}
	public void setTime(Date time) {
		this.time = time;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

}
