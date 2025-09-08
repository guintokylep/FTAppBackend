package fitnesstracker.domain.dao.impl;

import fitnesstracker.domain.dao.UserDao;
import fitnesstracker.domain.dto.UserDTO;
import fitnesstracker.domain.entity.FuserM01;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {


    @Autowired
    private EntityManager em;

    @Override
    public List<FuserM01> findUser(UserDTO userDTO) {

        StringBuilder sb = new StringBuilder();

        sb.append("SELECT ");
        sb.append("* ");
        sb.append("FROM ");
        sb.append("m_user ");
        sb.append("WHERE  ");
        sb.append("	username = ?  ");
        sb.append("AND  ");
        sb.append(" password = ?  ");

        @SuppressWarnings("unchecked")
        List<FuserM01> result = (List<FuserM01>) em.createNativeQuery(sb.toString(), FuserM01.class)
                .setParameter(1, userDTO.getUsername())
                .setParameter(2, userDTO.getPassword())
                .getResultList();

        return result;
    }

    @Override
    public List<FuserM01> findUsername( UserDTO userDTO ) {

        StringBuilder sb = new StringBuilder();

        sb.append("SELECT ");
        sb.append("* ");
        sb.append("FROM ");
        sb.append("m_user ");
        sb.append("WHERE  ");
        sb.append("	LOWER(username) = ?  ");

        @SuppressWarnings("unchecked")
        List<FuserM01> result = (List<FuserM01>) em.createNativeQuery(sb.toString(), FuserM01.class)
                .setParameter(1, userDTO.getUsername().toLowerCase())
                .getResultList();

        return result;
    }

    @Transactional
    public UserDTO registerUser( UserDTO userDTO ) {

        FuserM01 fuserM01 = new FuserM01(userDTO) ;

        em.persist(fuserM01);

        return userDTO;
    }
}
