package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionMetricRequiredLabelRule(String message) implements PendingSubmissionMetricRule {
    @Override
    public List<String> check(PendingSubmissionMetric item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
