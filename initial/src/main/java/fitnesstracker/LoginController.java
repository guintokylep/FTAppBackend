package fitnesstracker;

import fitnesstracker.domain.dto.UserDTO;
import fitnesstracker.domain.logic.UserLogic;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    @Autowired
    private UserLogic userLogic;

    @GetMapping("/fitness")
    public String init(Model model, HttpServletRequest request ) {

        request.getSession().setAttribute("login", null);

        return "login";
    }

    @ResponseBody
    @RequestMapping(value = "/fitness/login", headers = {
        "content-type=application/json" }, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
    public Boolean login( Model model, HttpServletRequest request,  @RequestBody UserDTO userDTO ) {

        boolean valid = false;

        valid = userLogic.findUser(userDTO);

        if( valid ) {
            request.getSession().setAttribute("login", "true");
        }
        System.out.println("whats up "+ valid);
        return valid;
    }
}
