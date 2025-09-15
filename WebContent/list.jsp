<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.vo.Person" %>
<%@ page import="com.dao.PersonDao" %>
<%@ page import="com.mybatis.MyBatisConnectionFactory" %>
<%@ page import="com.vo.Person" %>

<% request.setCharacterEncoding("utf-8");%>

<%
	PersonDao personDao = new PersonDao(MyBatisConnectionFactory.getSqlSessionFactory());
	
	// Show all data
	List<Person> persons = personDao.selectAll();
	
	out.println("<a href=list.jsp>[list]</a> <a href=insert_form.html>[insert]</a><br>");
	out.println("---------------------------------<br>");
	out.println("<b>@ List</b><br><br>");
	
	out.println("<table border=1 width=200>");
	
	for (int i=0; i<persons.size(); i++) {
		out.println("<tr>");
		out.println("	<td>" + persons.get(i).getId() + "</td>");
		out.println("	<td><a href=content.jsp?id="+persons.get(i).getId()+">" + persons.get(i).getName() + "</a></td>");
		out.println("<tr>");
	}
	
	out.println("</table>");
%>