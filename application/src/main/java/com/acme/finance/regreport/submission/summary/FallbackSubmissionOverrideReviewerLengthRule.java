package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionOverrideReviewerLengthRule(int maxLength) implements FallbackSubmissionOverrideRule {
    @Override
    public List<String> check(FallbackSubmissionOverride item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
