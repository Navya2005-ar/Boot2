package com.project2.Boot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class MessageRunner implements CommandLineRunner {
	@Autowired
	MyExtension me;
	@Override
	public void run(String... args) throws Exception {
		System.out.println("From Message Runner class");
		System.out.println(me);
		
	}

}
