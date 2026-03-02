package org.hartford.jpa_security.service;

import org.hartford.jpa_security.entity.MyUser;
import org.hartford.jpa_security.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
public class UserService implements UserDetailsService {
    private final UserRepo repo;
    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MyUser user = repo.findById(username).orElseThrow(()->new UsernameNotFoundException("User not found"));

        return new User(
            user.getUname(),
            user.getPassword(),
                Collections.singleton(
                        new SimpleGrantedAuthority("ROLE_"+user.getRole())
                )
        );
    }
}
