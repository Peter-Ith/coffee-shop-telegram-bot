package com.setec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.setec.entities.Booked;
import com.setec.repos.BookedRepo;
import com.setec.telegrambot.MyTelegramBot;


@Controller
public class MyController {
		//http://localhost:8080/
		@GetMapping({"/","/home"})
		public String home(Model mod) {
			Booked booked = new Booked(1, 
								"Peter Ith", 
								"098778877", 
								"ithpeter@example.com", 
								"10/03/2025", 
								"10:30 AM", 5);
			mod.addAttribute("booked",booked);
			return "index";
		}
		
		@GetMapping("/about")
		public String about() {
			return "about";
		}
		
		@GetMapping("/service")
		public String service() {
			return "service";
		}

		@GetMapping("/menu")
		public String menu() {
			return "menu";
		}
		
		@GetMapping("/reservation")
		public String reservation(Model mod) {
			Booked booked = new Booked(1, 
									"Ith Peter", 
									"098888888", 
									"peter@example.com", 
									"09/03/2025", 
									"8:30 AM", 5);
			mod.addAttribute("booked",booked);
			return "reservation";
		}

		@GetMapping("/testimonial")
		public String testimonial() {
			return "testimonial";
		}
		
		@GetMapping("/contact")
		public String contact() {
			return "contact";
		}
		
		@Autowired
		private BookedRepo bookedrepo;
		
		@Autowired
		private MyTelegramBot bot;
		
		@PostMapping("/success")
		public String success(@ModelAttribute Booked booked) {
			bookedrepo.save(booked);
			String telegramMessage = String.format(
			        "📋 New Booking Received 📋\n\n" +
			        "👤 Name: %s\n" +
			        "📞 Phone: %s\n" +
			        "📧 Email: %s\n" +
			        "📅 Date: %s\n" +
			        "⏰ Time: %s\n" +
			        "👥 Persons: %d\n" +
			        "🆔 Booking ID: %d",
			        booked.getName(),
			        booked.getPhoneNumber(),
			        booked.getEmail(),
			        booked.getDate(),
			        booked.getTime(),
			        booked.getPerson(),
			        booked.getId()
			    );
			    
			    bot.message(telegramMessage);
			return "success";
		}
}
