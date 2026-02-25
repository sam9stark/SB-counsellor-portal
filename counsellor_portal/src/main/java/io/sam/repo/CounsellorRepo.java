package io.sam.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import io.sam.entities.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {

	// select* from counsellor_tbl where email =email and pwd = pwd
	public Counsellor findByEmailAndPwd(String email, String pwd);

	public Optional<Counsellor> findByEmail(String email);
}
