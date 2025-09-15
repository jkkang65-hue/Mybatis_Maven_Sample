import java.util.List;

import com.dao.PersonDao;
import com.mybatis.MyBatisConnectionFactory;
import com.vo.Person;


public class Main {

	public static void main(String[] args) {
		PersonDao personDao = new PersonDao(MyBatisConnectionFactory.getSqlSessionFactory());
		
		
		Person person = new Person();
		
//		List<Person> persons = personDao.selectAll();
//		
//		for (int i=0; i<persons.size(); i++)
//			personDao.delete(i);
		
		//person.setName("강줄기");
		//int id = personDao.insert(person);
		
		List<Person> persons = personDao.selectAll();
	}

}
