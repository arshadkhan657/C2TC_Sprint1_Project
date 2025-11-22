package com.tnsif.Admin_Service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.Admin_Service.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

}
