package fitnesstracker.domain.logic;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;

import fitnesstracker.domain.dao.UserDao;
import fitnesstracker.domain.dto.UserDTO;
import fitnesstracker.domain.entity.FuserM01;

@Component
public class UserLogic {

    @Autowired
    private UserDao userDao;


    public Boolean findUser( UserDTO userDTO ) {

        boolean valid = false ;

        List<FuserM01> user = new ArrayList<>();

        user = userDao.findUser( userDTO );

        if( !user.isEmpty() ) {
            valid = true;
        }


        return valid;
    }

    public List<String> registerUser( UserDTO userDTO ) {

        int exist =  userDao.findUsername( userDTO ).size();
        List<String>  message = new ArrayList<>();

        if( exist > 0 ) {

            message.add("error");
            message.add("Username is already exist.");
        }
        else {

            UserDTO user = new UserDTO();

            user = userDao.registerUser( userDTO );

            message.add("success");
            message.add("Registration completed succesfully");

        }

        return message;
    }

}