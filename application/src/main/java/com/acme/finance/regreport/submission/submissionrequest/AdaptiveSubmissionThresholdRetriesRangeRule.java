package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionThresholdRetriesRangeRule(int min, int max) implements AdaptiveSubmissionThresholdRule {
    @Override
    public List<String> check(AdaptiveSubmissionThreshold item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
