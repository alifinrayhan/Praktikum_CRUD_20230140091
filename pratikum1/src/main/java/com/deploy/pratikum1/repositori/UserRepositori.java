package com.deploy.pratikum1.repositori;

import com.deploy.pratikum1.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositori extends JpaRepository<User, String> {

}
