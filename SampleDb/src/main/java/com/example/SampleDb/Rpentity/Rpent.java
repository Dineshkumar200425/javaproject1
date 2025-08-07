package com.example.SampleDb.Rpentity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="studentdetails")
public class Rpent {
@Id
@GeneratedValue(strategy=GenerationType.SEQUENCE)	
@Column(name="S_no")
	private int s_no;
public int getS_no() {
	return s_no;
}
public void setS_no(int s_no) {
	this.s_no = s_no;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public String getTravel() {
	return travel;
}
public void setTravel(String travel) {
	this.travel = travel;
}
@Column(name="S_name")
private String name;
@Column(name="S_department")
private String department;
@Column(name="S_travel")
private String travel;
}
