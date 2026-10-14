package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentMetricRequiredNotesRule(String message) implements ScheduledCommitmentMetricRule {
    @Override
    public List<String> check(ScheduledCommitmentMetric item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
