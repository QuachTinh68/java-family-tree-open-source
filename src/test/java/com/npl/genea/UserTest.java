package com.npl.genea;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.annotation.Rollback;

import com.npl.genea.dao.user.UserDao;
import com.npl.genea.entity.Role;
import com.npl.genea.entity.User;

@DataJpaTest(showSql = true)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
public class UserTest {

	@Autowired
	private UserDao repoU;

	@Autowired
	private TestEntityManager entityManager;

	@Test
	public void testCreateU() {
		String thispass = "123456";

		Role roleAdmin = entityManager.find(Role.class, 1);

		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String pass = passwordEncoder.encode(thispass);
		String checkpass = repoU.encryptPass(thispass);

		User u = new User();
		u.addRole(roleAdmin);
		u.setUserName("admin02");
		u.setName("Tinh");
		u.setPassword(pass);
		u.setCheckPass(checkpass);
		u.setEmail("quachtinhit04@gmail.com");
		u.setEnabled(true);
		u.setCreatedTime(new Date());
		u.setUpdatedTime(new Date());
		u.setPhone("098123456");
		u.setWorkUser("tinh");
		u.setGender("Nam");
		u.setLogTime(new Date());

		User save = repoU.save(u);
		assertThat(save.getId()).isGreaterThan(0);
	}

}
