package com.portfolio.EntertainmentTickets.repository;

import com.portfolio.EntertainmentTickets.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
