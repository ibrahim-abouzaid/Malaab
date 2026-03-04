package com.ITS.Malaab.Service;

import com.ITS.Malaab.Entity.User;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface UserService {
    User save(User user);
    User update(User user,UUID id);// to update i need to check it is the same user
    User getUser(UUID id);
    boolean Delete (UUID id);

}
