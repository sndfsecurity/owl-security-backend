
package com.owlsecurity.portal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.owlsecurity.portal.entity.Client;

public interface ClientRepository
        extends JpaRepository<Client, Long> {

    Optional<Client> findByUserId(Long userId);

    @Query("SELECT c.status FROM Client c WHERE c.userId = " +
           "(SELECT u.id FROM User u WHERE u.email = :email)")
    Optional<String> findStatusByUserEmail(
            @Param("email") String email
    );
}



