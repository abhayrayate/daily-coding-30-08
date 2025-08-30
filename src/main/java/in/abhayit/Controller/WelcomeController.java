package in.abhayit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {

	// http://localhost:8080/msg?name=ashok
	@GetMapping("/msg")
	 public ModelAndView getMsg(@RequestParam("name") String name)
	 {
		 ModelAndView mav = new ModelAndView();
		 String msgtext  =name+", Good Evening";
		  mav.addObject("message", msgtext);
		  
		  mav.setViewName("index");
		 
		 return mav;
		 
	 }
	//http://localhost:8080/book?name=Abhay&author=niks
	
	@GetMapping("/book")
	 public ModelAndView BookData(String name,String author)
	 {
		 ModelAndView mav = new ModelAndView();
		 String msgtext  =name+", Good Evening ,"+author;
		  mav.addObject("message", msgtext);
		  
		  mav.setViewName("index");
		 
		 return mav;
		 
	 }
	 
	}
