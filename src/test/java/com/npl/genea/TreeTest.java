package com.npl.genea;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

import com.npl.genea.dao.tree.TreeDao;
import com.npl.genea.dao.user.UserDao;
import com.npl.genea.entity.Tree;
import com.npl.genea.entity.User;

@DataJpaTest(showSql = true)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
public class TreeTest {

	@Autowired private TreeDao tdao;
	@Autowired private UserDao udao;
	
	
	@Test
	public void testCreate() {
		
		User u = udao.findById(2).get();
		
		Tree dad = tdao.findById(2).get();
		Tree mom = tdao.findById(10).get();
		Tree parentId = tdao.findById(2).get();
		Tree patriId = tdao.findById(2).get();
		
		Tree t = new Tree();
		
		t.setCreatedTime(new Date());
		t.setUpdatedTime(new Date());
		t.setWorkDate(new Date());
		t.setWorkUser("nghia");
		
		t.setName("Trần Hoài Biển");
		t.setPatriar("N");
		t.setGender("M");
		t.setGeneration(2);
		t.setClan("Y");
		
		t.setDadId(dad);
		t.setMomId(mom);
		t.setPatriId(patriId);
		
//		t.setParentId(parentId);
		
		t.setEmail("test@gmail.com");
		t.setPhone("0987797979");
		t.setPlaceDie("Dĩ An");
		t.setPlaceBirth("Thuận An");
		
		t.setUserId(u);
		
		Tree save = tdao.save(t);
		
		assertThat(save.getId()).isGreaterThan(0);
		
	}
	
}
