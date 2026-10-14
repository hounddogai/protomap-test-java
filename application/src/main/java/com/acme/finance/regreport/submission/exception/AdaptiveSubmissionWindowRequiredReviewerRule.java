package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionWindowRequiredReviewerRule(String message) implements AdaptiveSubmissionWindowRule {
    @Override
    public List<String> check(AdaptiveSubmissionWindow item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
