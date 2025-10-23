package com.npl.genea;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

import com.npl.genea.entity.setting.SettingCategory;
import com.npl.genea.service.setting.SettingRepository;

import com.npl.genea.entity.setting.Setting;

@DataJpaTest(showSql = true)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
public class SettingTest {

	@Autowired private SettingRepository stRe;
	
//	@Test
//	public void testCreateCurrencySettings() {
//		Setting COPYRIGHT 				       = new Setting("COPYRIGHT", "Copyright © 2022 ❤️ by NghiaIT", SettingCategory.GENERAL);
//		Setting SITE_LOGO				       = new Setting("SITE_LOGO", "/site-logo/logo.png", SettingCategory.GENERAL);
//		Setting SITE_NAME 				       = new Setting("SITE_NAME", "Nghia IT", SettingCategory.GENERAL);
//		Setting NAME_SHOP 				       = new Setting("NAME_SHOP", "POST CAFE", SettingCategory.GENERAL);
//		Setting ADDRESS_COMPANY	 		       = new Setting("ADDRESS_COMPANY", "Thử Đức, TP.HCM", SettingCategory.GENERAL);
//		Setting LINK_ZALO 				       = new Setting("LINK_ZALO", "https://zalo.me/0368023380", SettingCategory.GENERAL);
//		Setting LINK_FB 				       = new Setting("LINK_FB", "https://www.facebook.com/nguyenvannghia1622it/", SettingCategory.GENERAL);
//		Setting LINK_YT 				       = new Setting("LINK_YT", "https://www.youtube.com/@it-developerwebsitejava2352", SettingCategory.GENERAL);
//		Setting PHONE 					       = new Setting("PHONE", "0368023380", SettingCategory.GENERAL);
//		Setting TEL 					       = new Setting("TEL", "02845445454", SettingCategory.GENERAL);
//		Setting TIMES 					       = new Setting("TIMES", "9h - 21h", SettingCategory.GENERAL);
//		Setting EMAIL_COMPANY 			       = new Setting("EMAIL_COMPANY", "nghia.nguyen1622@gmail.com", SettingCategory.GENERAL);
//		Setting TAXNO 					       = new Setting("TAXNO", "23485113", SettingCategory.GENERAL);
//	                                     
//		stRe.saveAll(List.of(
//				COPYRIGHT 				       ,
//				SITE_LOGO 			       ,
//				SITE_NAME 		       ,
//				NAME_SHOP       ,
//				ADDRESS_COMPANY        ,
//				LINK_ZALO        ,
//				LINK_FB 			       ,
//				LINK_YT 		       ,
//				PHONE 				       ,
//				TEL 				       ,
//				TIMES 			       ,
//				EMAIL_COMPANY 			,
//				TAXNO
//				));
//	}
	
	@Test
	public void testAddContact() {
		Setting CONTENT_INTRODUCE 				       = new Setting("CONTENT_INTRODUCE", "Copyright © 2022 ❤️ by NghiaIT", SettingCategory.GENERAL);
		Setting CONTENT_INSTRUCT 				       = new Setting("CONTENT_INSTRUCT", "Copyright © 2022 ❤️ by NghiaIT", SettingCategory.GENERAL);
		
		stRe.saveAll(List.of(
				CONTENT_INTRODUCE 				       ,
				CONTENT_INSTRUCT 			       
				));
	}
	@Test
	public void testMAP() {
		Setting MAP_KEY 				       = new Setting("MAP_KEY", "Copyright © 2022 ❤️ by NghiaIT", SettingCategory.GENERAL);
		
		stRe.saveAll(List.of(
				MAP_KEY 				       
				));
	}
}
