package com.example.Webapp.CheckOut;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Webapp.Entity.BookingEntity;
import com.example.Webapp.Entity.CartDetailsEntity;
import com.example.Webapp.Repository.BookingRepository;
import com.example.Webapp.Repository.CartRepository;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
@Controller
public class CheckOut {

	@Autowired
	CartRepository cartrepo;
	@Autowired
	BookingRepository bookrepo;
	@GetMapping("/checkout")
	public String loadPage(Model model,HttpSession session,@ModelAttribute BookingEntity bookingForm)
	{
		//session 
		String phonenumber=(String)session.getAttribute("phonenumber");
		if(phonenumber==null)
			return "redirect:/login1";
		//System.out.println(phonenumber);
		//address
		List<BookingEntity> address=bookrepo.findByPhonenumber(phonenumber);
		
			//System.out.println(address.size());
			HashSet<String> unique= new HashSet<>();
			HashMap<String,Integer>freq_address=new HashMap<>();
					for(BookingEntity record:address)
						{
						  String key = normalizeAddress(
						            record.getAddress(),
						            record.getLandmark());
						  	System.out.println("bew "+key);
						    freq_address.put(key, freq_address.getOrDefault(key, 0) + 1);
						}
					String frequentAddress = "";
					int max = 0;

					for (Map.Entry<String, Integer> entry : freq_address.entrySet()) {

					    if (entry.getValue() > max) {
					        max = entry.getValue();
					        frequentAddress = entry.getKey();
					    }
					}

					System.out.println("Most Frequent: " + frequentAddress);
					System.out.println("Count: " + max);
		//System.out.println("Frequent address "+freq_address);
		List<CartDetailsEntity>list=cartrepo.findByPhonenumber(phonenumber);
		System.out.println("this is cast size "+list.size());
		if(list.isEmpty())
		{
			 model.addAttribute("error", "Cart is empty. Please add a service before checkout.");
			 return "redirect:/home";
		}
//		if (bookingForm.getName() == null || bookingForm.getName().isBlank()
//	            || bookingForm.getAddress() == null || bookingForm.getAddress().isBlank()) {
//	        model.addAttribute("error", "Name and Address are required.");
//	        model.addAttribute("booking", bookingForm); // preserve form data
//	        return "checkout";
//	    }

			float total=0.0f;
		model.addAttribute("list", list);
		//List<BookingEntity> address=
		for(CartDetailsEntity cart:list)
		{
//			BookingEntity book=new BookingEntity();
//			book.setServicename(cart.getServicename());
//			book.setName(bookingForm.getName());
//			book.setAddress(bookingForm.getAddress());
//			book.setLandmark(bookingForm.getLandmark());
//			book.setPhonenumber(phonenumber);
//			book.setSphonenumber(bookingForm.getSphonenumber());
//			book.setDate(LocalDate.now());
//			book.setTime(LocalTime.now());
//			book.setPrice(cart.getPrice());
			System.out.println();
			total+=cart.getPrice();
			//book.setState("Pending");
			//bookrepo.save(book);
			
		}
		System.out.println("total amount "+total);
		model.addAttribute("total",total);
		
		System.out.println(unique.size()+" "+unique);
		return "checkout";
	}
	@PostMapping("checkout")
	public String checkOut(@ModelAttribute BookingEntity bookingForm,Model model,HttpSession session)
	{
		String phone=(String)session.getAttribute("phonenumber");
		if(phone==null || phone.isEmpty())
		{
			model.addAttribute("error", "User not logged in.");
			return "redirect:/login";
		}
		
		List<CartDetailsEntity>list=cartrepo.findByPhonenumber(phone);
		if(list.isEmpty())
		{
			 model.addAttribute("error", "Cart is empty. Please add a service before checkout.");
			 return "redirect:/home";
		}
		if (bookingForm.getName() == null || bookingForm.getName().isBlank()
	            || bookingForm.getAddress() == null || bookingForm.getAddress().isBlank()) {
	        model.addAttribute("error", "Name and Address are required.");
	        model.addAttribute("booking", bookingForm); // preserve form data
	        return "checkout";
	    }

			float total=0.0f;
		//	model.addAttribute("list", list);
		for(CartDetailsEntity cart:list)
		{
			BookingEntity book=new BookingEntity();
			book.setServicename(cart.getServicename());
			book.setName(bookingForm.getName());
			book.setAddress(bookingForm.getAddress());
			book.setLandmark(bookingForm.getLandmark());
			book.setPhonenumber(phone);
			book.setSphonenumber(bookingForm.getSphonenumber());
			book.setDate(LocalDate.now());
			book.setTime(LocalTime.now());
			book.setPrice(cart.getPrice());
			total+=book.getPrice();
			book.setState("Pending");
			bookrepo.save(book);
			
		}
		System.out.println("total amount +total");
		model.addAttribute("total",total);
		cartrepo.deleteAll(list);
		return "successpage";
	}
	 static String normalizeAddress(String address, String landmark) {

		// System.out.println("Calling");
		    return (address + " " + landmark)
		            .toLowerCase()
		            .replaceAll("[,.-]", "")
		            .replaceAll("\\s+", " ")
		            .trim();
		}	

	
}
