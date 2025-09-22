package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;

	@GetMapping(value = "/rest")
	public String getBody() {
		String url = "http://localhost:3030/get?a=Hello&b=hi";
		ResponseEntity<String> a = rt.exchange(url, HttpMethod.GET, null, String.class);
		String b = a.getBody();
		return b;
	}

	@GetMapping(value = "/path")
	public String getPath() {
		String url = "http://localhost:3030/word/name/namse";
		ResponseEntity<String> a = rt.exchange(url, HttpMethod.GET, null, String.class);
		String b = a.getBody();
		return b;
	}
 
	@GetMapping(value = "/restmax/{a}/{b}")
	public int getmax(@PathVariable int a, @PathVariable int b) {
		String url = "http://localhost:3030/max/" + a + "/" + b;
		ResponseEntity<Integer> m = rt.exchange(url, HttpMethod.GET, null, int.class);
		int c = m.getBody();
		return c;
	}

	@GetMapping(value = "/pojo")
	public List<EmployeePojo> getpost() {
		String url = "http://localhost:1992/details/API/getall";
List<EmployeePojo> ey = rt.exchange(url, HttpMethod.GET, null, new
						ParameterizedTypeReference<List<EmployeePojo>>(){}).getBody();
		return ey;
	}
	
}
