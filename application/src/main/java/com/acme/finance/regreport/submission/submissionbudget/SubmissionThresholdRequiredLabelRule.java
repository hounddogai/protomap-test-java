package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionThresholdRequiredLabelRule(String message) implements SubmissionThresholdRule {
    @Override
    public List<String> check(SubmissionThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
