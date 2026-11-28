package Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

//@RestController
@Controller
public class Welcome {

//    @RequestMapping("/welcome")
//    @RequestMapping("/welcome")
//    @ResponseBody
    @GetMapping("/welcome")
    @ResponseBody
    public String welcome(){
        return "Welcome";
    }
}
