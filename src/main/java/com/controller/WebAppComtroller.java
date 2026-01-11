package com.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebAppComtroller {
 @GetMapping(value="/get")
 public String getHello() {
	 return"hello world";
 //http://localchost:8080/get
 }
 
 @GetMapping(value="/get/{a}/{b}")
	 public String getName(@PathVariable String a,@PathVariable int b) {
		 return "Hello"+" "+a+""+b ;
  //http://localchost:8080/get/karthi/33	 
 }
 
 @GetMapping(value="getInt/{a}/{b}/{c}/{d}")
 public int getmax(@PathVariable int a,@PathVariable int b,@PathVariable int c,@PathVariable int d) {
 if(a>b&&a>c&&a>d) {
	 return a;
 }
	 else if(b>a&&b>c&&b>d) {
		 return b;
	 }
	 else if(c>a&&c>b&&c>d) {
		 return c;
	 }
	 else if(d>a&&d>b&&d>c) {
		 return d;
 }
	 else {
		 return 0;
	 }
 //http://localhost:8080/getInt/23/25/96/99
 }
 @GetMapping (value="/get/{a}")
 public Integer getmax(@PathVariable int[]a){
	 int max=a[0];
	 for(int i=0;i<a.length;i++) {
		 if(a[i]>max) {
			 max=a[i];
		 }
	 }
	 return max;
	 //http://localhost:8080/get/1,3,9,5,6
 }
 @GetMapping(value="/getMaxInt")
 public String getMax(@RequestParam Integer a,@RequestParam Integer b) {
	 if(a>b) {
		 return a+"is maxmum";
		 }
	 else {
		 return b+"is maxmum";
		 
	 }
	 //http://localhost:8080/getMaxInt?a=23&b=55
 }
 @GetMapping(value="/getone")
 public String getUserName(@RequestParam String a,@RequestParam String b) 
 {
	
	 if (a.equals("onesoft") && b.equals("onesofts@904030")){ 
		
		return  "Access verufied";
	 }
	 else {
		 return "Access denied";
		 
	 }
	 //http://localhost:8080/getone?a=onesoft&b=onesoft@904030
 }
	 @GetMapping (value="/getEmpDetail")
	 public Employee getEmp(@RequestBody Employee e) {
	 	return e;
	
	 }
//     http://localhost:8080/getEmpDetail     [{"Name": "Karthi" ,"age": 32,"salary": 23000,"gender": "male"}
	 
	 @GetMapping(value="getEmp")
	 public List<Employee> getemp(@RequestBody List<Employee> a) {
	
		 return a;
	 }
//	       http://localhost:8080/getemp           [{"Name": "Karthi" ,"age": 32,"salary": 23000,"gender": "male"},
//	                                               {"Name":"kumar","age":30,"salary":24000,"gender":"male"},
//	                                               {"Name":"Ram","age":31,"salary":20000,"gender":"male"}]
	 @GetMapping(value="/getlength/{a}")
	 public Integer  getlength(@PathVariable List<Integer> a ){
    int sum=0;
                                      //int total=0;
    for(int i=0;i<a.size();i++) {    //for(int i=0;i<6;i++){
    	sum=sum+a.get(i);            //sum=sum+i;
    	                             //total=sum+total;   // postman 5valuse only
                                     //  }
    }                                 //return total;
    return sum;
    	 
}
	 @GetMapping(value="/getprime/{a}/{b}")
	 public List<Integer> getprime(@PathVariable Integer a,@PathVariable Integer b) {
		 ArrayList<Integer>prime=new ArrayList<>();
		 for(int i=a;i<b;i++) {
			 boolean  isprime=true;
		for(int j=2;j<i;j++) {	 
			 if(i%j==0) {
				 isprime=false;
				 break;
			 }
		}
		if(isprime==true) {
			prime.add(i);
		}
		 }
	 
	 return prime;
	 }
	 }
