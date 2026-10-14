package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalSubmissionThresholdRequiredReviewerRule(
        String message) implements RegionalSubmissionThresholdRule {
    @Override
    public List<String> check(RegionalSubmissionThreshold item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
