package com.devsuperior.dscatalog.repositories;

import com.devsuperior.dscatalog.endities.Category;
import com.devsuperior.dscatalog.endities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
