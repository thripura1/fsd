package com.klu.fsd;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="delivery")
public class Delivery
{
 @Id
 private int id;
 private String name;
 private String date;
 private String status;
 private String address;

 public Delivery()
 {

 }

 public int getId()
 {
  return id;
 }

 public void setId(int id)
 {
  this.id = id;
 }

 public String getName()
 {
  return name;
 }

 public void setName(String name)
 {
  this.name = name;
 }

 public String getDate()
 {
  return date;
 }

 public void setDate(String date)
 {
  this.date = date;
 }

 public String getStatus()
 {
  return status;
 }

 public void setStatus(String status)
 {
  this.status = status;
 }

 public String getAddress()
 {
  return address;
 }

 public void setAddress(String address)
 {
  this.address = address;
 }
}