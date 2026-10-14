package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionSnapshotRequiredReviewerRule(String message) implements SeasonalSubmissionSnapshotRule {
    @Override
    public List<String> check(SeasonalSubmissionSnapshot item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
