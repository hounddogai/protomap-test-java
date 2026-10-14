package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentMetricNotesLengthRule(int maxLength) implements ScheduledCommitmentMetricRule {
    @Override
    public List<String> check(ScheduledCommitmentMetric item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
