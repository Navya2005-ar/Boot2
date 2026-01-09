package com.project2.Boot2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class MyExtension {
	@Value("${my.loc}")
	private String location;
	@Value("${my.ext}")
	private String extension;
	@Override
	public String toString() {
		return "MyExtension [location=" + location + ", extension=" + extension + "]";
	}
	

}
