package fitnesstracker.domain.dao;

import fitnesstracker.domain.dto.UserDTO;
import fitnesstracker.domain.entity.FuserM01;

import java.util.List;

public interface UserDao {

    public List<FuserM01> findUser(UserDTO userDTO );

    public List<FuserM01> findUsername( UserDTO userDTO );

    public UserDTO registerUser( UserDTO userDTO );
}
