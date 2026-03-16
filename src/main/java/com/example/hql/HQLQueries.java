package com.example.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.persistence.EntityManager;

import com.example.entity.Product;

@Component
public class HQLQueries {

 @Autowired
 EntityManager entityManager;

 public void runQueries() {

  Session session = entityManager.unwrap(Session.class);

  // Sort price ascending
  Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC",Product.class);
  List<Product> list1 = q1.getResultList();

  // Sort price descending
  Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC",Product.class);

  // Sort by quantity highest
  Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC",Product.class);

  // Pagination
  Query<Product> q4 = session.createQuery("FROM Product",Product.class);
  q4.setFirstResult(0);
  q4.setMaxResults(3);

  // Aggregates
  Query<Long> count = session.createQuery("SELECT COUNT(*) FROM Product",Long.class);

 }

}