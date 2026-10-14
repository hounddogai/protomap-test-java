package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionMetricLabelLengthRule(int maxLength) implements PendingSubmissionMetricRule {
    @Override
    public List<String> check(PendingSubmissionMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
