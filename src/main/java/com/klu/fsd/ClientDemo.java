package com.klu.fsd;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record
  Delivery d = new Delivery();
  d.setId(101);
  d.setName("Laptop Delivery");
  d.setDate("2026-03-12");
  d.setStatus("Delivered");
  d.setAddress("Hyderabad");

  session.save(d);

  System.out.println("Record Inserted Successfully");

  tx.commit();

  // Delete using HQL with positional parameter

  Transaction tx2 = session.beginTransaction();

  String hql = "delete from Delivery where id=?1";

  Query q = session.createQuery(hql);
  q.setParameter(1,101);

  int result = q.executeUpdate();

  System.out.println("Deleted Records = " + result);

  tx2.commit();

  session.close();
  sf.close();
 }
}