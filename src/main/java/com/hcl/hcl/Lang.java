package com.hcl.hcl;

import org.springframework.stereotype.Component;

@Component
public class Lang {

	private String name;
	private String description;
	private String year;
	public Lang(String name, String description, String year) {
		super();
		this.name = name;
		this.description = description;
		this.year = year;
	}
	public Lang() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	@Override
	public String toString() {
		return "Lang [name=" + name + ", description=" + description + ", year=" + year + "]";
	}
	
	
	
}
