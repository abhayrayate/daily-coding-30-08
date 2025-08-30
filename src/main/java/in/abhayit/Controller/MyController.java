package in.abhayit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {

	//First Approach 
	@GetMapping("/welcome")
	 public ModelAndView getWelcome(@RequestParam String  name)
	 {
		 ModelAndView mav = new ModelAndView();
		 String text=name +"Welcome to Ashok It";
		  mav.addObject("message", text);
		  
		  mav.setViewName("index");
		 
		 return mav;
		 
	 }

	
	
	//Second Approach 
	
	@GetMapping("/greet")
	public String getGreet(@RequestParam String name , Model model)
	{
		model.addAttribute("message", name+ " Hello!!");
		return "index";
		
	}
}
