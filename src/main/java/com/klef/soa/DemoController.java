package com.klef.soa;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {
List<Employee> emplist=new ArrayList<>();
	@GetMapping("/")
	public String home() {
		return "Demo Service Project";
	}
	
	
	@PostMapping("/addemp")
	public ResponseEntity<?> addemployee(@RequestBody Employee e) {
		emplist.add(e);
		return ResponseEntity.status(201).body("Employee added Successfull");
	}
	@GetMapping("/displayall")
	public ResponseEntity<?> displayall(){
		if(emplist.size()>0) {
			return ResponseEntity.status(200).body(emplist);
		}else {
			return ResponseEntity.status(404).body("No Employee Object");
		}
	}
	@GetMapping("/count")
	public int count() {
		return emplist.size();
	}
//	@GetMapping("/add")
//	public String add(@RequestParam int a,@RequestParam int b) {
//		return  "Output" +(a+b)+" ";
//	}
	@GetMapping("/add")
	public String add(@PathVariable int a,@PathVariable int b)
	{	
		return "Output" +(a+b) +" ";
	}
	
	@GetMapping("/getname/{a}/{b}")//placeholder's
	public String get(@PathVariable ("a")String fname,@PathVariable("b") String lname) {
		return fname+""+lname;
	}
	
	}


