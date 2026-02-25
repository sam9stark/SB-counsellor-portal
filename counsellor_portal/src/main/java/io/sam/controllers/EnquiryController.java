package io.sam.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import io.sam.dto.EnquiryDto;
import io.sam.services.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {

	@Autowired
	private EnquiryService enqService;

	@GetMapping("/enquiry")
	public String addEnquiry(Model model) {
		EnquiryDto enquiryDto = new EnquiryDto();
		model.addAttribute("enq", enquiryDto);

		return "addEnq";
	}

	@PostMapping("/enquiry")
	public String handleAddEnquiry(@ModelAttribute("enq") EnquiryDto enq, HttpServletRequest request, Model model) {

		HttpSession session = request.getSession(false);

		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");

		boolean upsertEnquiry = enqService.upsertEnquiry(enq, cid);

		if (upsertEnquiry) {
			model.addAttribute("smsg", "Enquiry Added");
		} else {
			model.addAttribute("emsg", "Failed to add Enquiry");
		}

		return "addEnq";
	}

	@GetMapping("/view-enqs")
	public String getEnquires(HttpServletRequest req, Model model) {

		HttpSession session = req.getSession(false);
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");

		List<EnquiryDto> enqList = enqService.getEnquiries(cid);
		model.addAttribute("enquires", enqList);

		EnquiryDto searchFormDto = new EnquiryDto();
		model.addAttribute("filterDto", searchFormDto);

		return "view-enqs";
	}

	@PostMapping("/filter-enqs")
	public String handleEnqsFilter(@ModelAttribute("filterDto") EnquiryDto filterDto, HttpServletRequest req,
			Model model) {

		HttpSession session = req.getSession(false);
		Integer cid = (Integer) session.getAttribute("COUNSELLOR_ID");

		List<EnquiryDto> enqList = enqService.filterEnqs(filterDto, cid);
		model.addAttribute("enquires", enqList);

		return "view-enqs";
	}

}
