package com.ecommerce.user.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommerce.user.enums.AccountStatus;
import com.ecommerce.user.enums.Role;
import com.ecommerce.user.model.User;
import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByEmail(String email);
	
	@Query("SELECT u FROM User u WHERE "+"(:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%',:email,'%'))) AND "+
											"(:role IS NULL OR u.role=:role) AND "+
											"(:accountStatus IS NULL OR u.accountStatus=:accountStatus)")
	List<User> findByFilters(@Param("email") String email, @Param("role") Role role,@Param("accountStatus") AccountStatus accountStatus);
		
}
