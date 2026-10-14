package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentThresholdGraceDaysRangeRule(
        int min,
        int max) implements ScheduledCommitmentThresholdRule {
    @Override
    public List<String> check(ScheduledCommitmentThreshold item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
