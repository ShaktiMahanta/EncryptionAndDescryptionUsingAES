package com.triangle;

import com.triangle.entity.CardDetails;
import com.triangle.repository.CardDetailsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EncriptionAndDecryptionAesApplicationTests {

	@Autowired
	private CardDetailsRepository cardDetailsRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testAesEncryptionDecryption() {
		CardDetails cardDetails = new CardDetails();
		cardDetails.setCardHolderName("1234567890123456");
		cardDetails.setCvv(123);
		cardDetails.setAmount(10000.0);
		cardDetails.setIsActive(false);

		cardDetailsRepository.save(cardDetails);

	}

	@Test
	void fetchDataFromDbById(){
		CardDetails cardDetails = cardDetailsRepository.findById(1).orElseThrow(()->new RuntimeException("Data not found"));
		System.out.println(cardDetails);
	}

}
