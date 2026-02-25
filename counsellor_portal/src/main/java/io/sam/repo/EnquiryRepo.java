package io.sam.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import io.sam.entities.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {

	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);

}
