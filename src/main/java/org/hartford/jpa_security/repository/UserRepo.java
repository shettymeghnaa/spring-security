package org.hartford.jpa_security.repository;

import org.hartford.jpa_security.entity.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<MyUser, String> {
}
