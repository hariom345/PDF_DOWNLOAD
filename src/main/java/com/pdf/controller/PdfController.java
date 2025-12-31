package com.pdf.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdf.model.FeedbackItem;
import com.pdf.service.PdfService;

@RestController
public class PdfController {
  @Autowired PdfService pdfService;
	@GetMapping("/download")
	public ResponseEntity<byte[]> downloadPdf() throws Exception {
	    Map<String, Object> data = new HashMap();
	    
	    // Header Info
	    data.put("userName", "Alex Johnson");
	    data.put("userEmail", "alex.j@enterprise.com");
	    data.put("organization", "Global Solutions Inc.");
	    data.put("feedbackDate", "October 31, 2023");

	    // Demo Feedback Questions
	    List<FeedbackItem> feedbacks = new ArrayList();
	    feedbacks.add(new FeedbackItem("Q-101", "How satisfied are you with our platform performance?", "5/5", "The application is extremely responsive even under heavy load."));
	    feedbacks.add(new FeedbackItem("Q-102", "Is the user interface intuitive and easy to navigate?", "4/5", "Generally good, but the settings menu could be more organized."));
	    feedbacks.add(new FeedbackItem("Q-103", "How would you rate the quality of our customer support?", "5/5", "The support team resolved my ticket within 30 minutes. Amazing!"));
	    feedbacks.add(new FeedbackItem("Q-104", "Likelihood of recommending us to a colleague?", "9/10", "I have already shared the platform details with my department head."));

	    data.put("feedbacks", feedbacks);

	    byte[] pdfBytes = pdfService.generateFeedbackPdf(data);

	    return ResponseEntity.ok()
	            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Feedback_Demo.pdf")
	            .contentType(MediaType.APPLICATION_PDF)
	            .body(pdfBytes);
	}
}
