package com.password;

public class PasswordAnalyzer {

    public int analyze(String password) {

        int score = 0;

        // 1. Length check
        if (password.length() >= 8) score += 20;
        if (password.length() >= 12) score += 10;

        // 2. Uppercase
        if (password.matches(".*[A-Z].*")) score += 15;

        // 3. Lowercase
        if (password.matches(".*[a-z].*")) score += 15;

        // 4. Numbers
        if (password.matches(".*\\d.*")) score += 15;

        // 5. Special Characters
        if (password.matches(".*[!@#$%^&*().,<>?].*")) score += 15;

        // 6. Repeated characters
        if (!password.matches(".*(.)\\1{1,}.*")) {
            score += 10; // no repetition → good
        }

        // 7. Sequential patterns
        if (!isSequential(password)) {
            score += 10;
        }

        return score;
    }


    private boolean isSequential(String password) {
        String seq = "abcdefghijklmnopqrstuvwxyz0123456789";

        String lower = password.toLowerCase();

        for (int i = 0; i < seq.length() - 2; i++) {
            String sub = seq.substring(i, i + 3);
            if (lower.contains(sub)) return true;
        }

        return false;
    }


    public String getRating(int score) {
        if (score < 40) return "Weak";
        if (score < 70) return "Moderate";
        return "Strong";
    }
}
