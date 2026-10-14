package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMetricRequiredOwnerIdRule(String message) implements SubmissionMetricRule {
    @Override
    public List<String> check(SubmissionMetric item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
