package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionOverrideRequiredReviewerRule(String message) implements FallbackSubmissionOverrideRule {
    @Override
    public List<String> check(FallbackSubmissionOverride item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
