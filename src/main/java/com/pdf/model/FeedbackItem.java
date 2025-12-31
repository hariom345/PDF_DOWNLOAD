package com.pdf.model;

public class FeedbackItem {
    private String id;
    private String question;
    private String answer;      // e.g., "5" or "Excellent"
    private String answerText;  // e.g., "The service was very fast."

    public FeedbackItem(String id, String question, String answer, String answerText) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.answerText = answerText;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public String getAnswerText() { return answerText; }
}