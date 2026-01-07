package com.order.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/orders")
public class OrderContoller {
	
	@GetMapping("/{id}")
	public String getMethodName(@PathVariable Integer id) {
		return new String("name order , id = " + id);
	}
	
	public static void main(String[] args) {
		
		Set<User> st = new HashSet<>();
		
		User user = new User("shoaib", 20);
		
		st.add(new User("shoaib", 20));
		
		st.add(new User("shoaib", 20));
		
		System.out.println(st.size());
		
	}
	
	static class User{
		String name;
		int age;
		
		
		 @Override
		    public int hashCode() {
		        return java.util.Objects.hash(name, age);
		    }

		    @Override
		    public boolean equals(Object obj) {
		        if (this == obj) return true;
		        if (obj == null || getClass() != obj.getClass()) return false;

		        User user = (User) obj;
		        return age == user.age && name.equals(user.name);
		    }
		
		
		public String getName() {
			return name;
		}



		public void setName(String name) {
			this.name = name;
		}



		public int getAge() {
			return age;
		}



		public void setAge(int age) {
			this.age = age;
		}



		User(String name , int age){
			this.name = name;
			this.age = age;
		}
	}
	

}
