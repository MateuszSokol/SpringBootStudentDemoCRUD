package com.animalicoding.cruddemo.dao;

import com.animalicoding.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO
{
    //define field for entity manager

    private EntityManager entityManager;
    //inject entity manager using constructor injection

    @Autowired
    public StudentDAOImpl(EntityManager entityManager)
    {
        this.entityManager = entityManager;
    }


    //implement save method


    @Transactional
    @Override
    public void save(Student theStudent)
    {
        entityManager.persist(theStudent);


    }

    @Override
    public Student findById(Integer id) {
       return entityManager.find(Student.class, id);
    }

    @Override
    public List<Student> findAll()
    {
        //create query
        TypedQuery<Student> theQuery = entityManager.createQuery("FROM Student",Student.class);

        //return query results
        return theQuery.getResultList();
    }

    @Override
    public List<Student> findByLastName(String theLastName)
    {
        //create a query

        TypedQuery<Student> theQuery = entityManager.createQuery(
                "FROM Student WHERE lastName =:theData",Student.class);

        //:theData works as a placeholder :)

        //set query parameters
        theQuery.setParameter("theData",theLastName);
        //return query results
        return theQuery.getResultList();
    }

    @Override
    // since we perform update database we need to add @Transacional
    @Transactional
    public void update(Student theStudent)
    {
        entityManager.merge(theStudent);

    }

    @Override
    @Transactional
    public void delete(int id)
    {
        // retrieve the student
        Student theStudent = entityManager.find(Student.class,id);

        //delete the student
        entityManager.remove(theStudent);


    }

    @Override
    @Transactional
    public int deleteAll()
    {

        return entityManager.createQuery("DELETE FROM Student").executeUpdate();
    }
}
