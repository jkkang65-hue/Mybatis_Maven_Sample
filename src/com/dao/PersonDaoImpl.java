package com.dao;

import java.util.List;

import com.vo.Person;

public interface PersonDaoImpl {
	List<Person>		selectAll();
	Person				selectById(int id);
	
	
	int insert(Person person);
	void update(Person person);
	int delete(int id);
}
