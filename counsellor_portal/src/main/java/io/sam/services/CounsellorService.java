package io.sam.services;

import io.sam.dto.CounsellorDto;

public interface CounsellorService {

	public CounsellorDto login(String email, String pwd);

	public boolean isEmailUnique(String email);

	public boolean register(CounsellorDto counsellorDto);
}
