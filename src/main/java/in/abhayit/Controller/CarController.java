package in.abhayit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CarController {

	@GetMapping("/car/{carid}/hyd")
	public ModelAndView getCarColor(@PathVariable Integer carid)
	{
		ModelAndView  mav= new ModelAndView();
		String color = null;
		
		if(carid>=100)
		{
			color="red";
		}
		else 
		{
			color="blue";
		}
		
		mav.addObject("message","Car Color is "+color);
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/stock/{brand}/location/{loc}")
	public ModelAndView getCarColor(@PathVariable String brand,@PathVariable String loc)
	{
		ModelAndView  mav= new ModelAndView();
		
		mav.addObject("message","In "+loc+" "+brand+" Cars out of stock");
		mav.setViewName("index");
		return mav;
	}
}
