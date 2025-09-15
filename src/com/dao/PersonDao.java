package com.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.vo.Person;

public class PersonDao implements PersonDaoImpl {
	SqlSessionFactory sqlSessionFactory = null;
	
	public PersonDao(SqlSessionFactory sqlSessionFactory) {
		this.sqlSessionFactory = sqlSessionFactory;
	}
	
	@Override
	public List<Person> selectAll()
	{
		List<Person> list = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			list = session.selectList("Person.selectAll");
		} finally {
			session.close();
		}
		
		System.out.println("debug> selectAll() : " + list);
		
		return list;
	}
	
	@Override
	public Person selectById(int id) {
		Person person = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			person = session.selectOne("Person.selectById", id);
		} finally {
			session.close();
		}
		
		return person;		
	}

	@Override
	public int insert(Person person) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
            id = session.insert("Person.insert", person);
        } finally {
            session.commit();
            session.close();
        }
        
        System.out.println("debug> insert(" + person + ") :  " + person.getId());
        
        return id;
	}

	@Override
	public void update(Person person) {
		int id;
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
            id = session.update("Person.update", person);
        } finally {
            session.commit();
            session.close();
        }
        
        System.out.println("debug> update(" + person.getName() + ") --> updated...");
	}
	
	@Override
	public int delete(int id) {
		SqlSession session = sqlSessionFactory.openSession();

		try {
			session.delete("Person.delete", id);
		} finally {
			session.commit();
			session.close();
		}

		System.out.println("debug> delete(id=" + id + ") --> deleted...");

		return 1;
	}


	
}