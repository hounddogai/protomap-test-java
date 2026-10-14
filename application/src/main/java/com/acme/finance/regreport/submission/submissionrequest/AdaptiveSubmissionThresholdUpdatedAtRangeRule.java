package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionThresholdUpdatedAtRangeRule(
        int min,
        int max) implements AdaptiveSubmissionThresholdRule {
    @Override
    public List<String> check(AdaptiveSubmissionThreshold item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
