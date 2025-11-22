package com.tnsif.Admin_Service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Admin_Service.entity.Admin;
import com.tnsif.Admin_Service.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    
    public List<Admin> getAllAdmins() {
            return adminRepository.findAll();
    }

    
    public Admin getAdminById(int id) {
    	return adminRepository.findById(id).get();
        
    }

    
    public Admin createAdmin(Admin admin) {
    	return adminRepository.save(admin);
    }

    
    public Admin updateAdmin(Admin admin) {
            return adminRepository.save(admin);
    }

    
    public void deleteAdmin(int id) {
            adminRepository.deleteById(id);
    }
}
