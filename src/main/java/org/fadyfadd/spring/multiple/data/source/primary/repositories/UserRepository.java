package org.fadyfadd.spring.multiple.data.source.primary.repositories;

import org.fadyfadd.spring.multiple.data.source.primary.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}