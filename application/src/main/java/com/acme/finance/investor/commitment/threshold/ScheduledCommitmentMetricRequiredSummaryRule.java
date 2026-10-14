package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentMetricRequiredSummaryRule(String message) implements ScheduledCommitmentMetricRule {
    @Override
    public List<String> check(ScheduledCommitmentMetric item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
