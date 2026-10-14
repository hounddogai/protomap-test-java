package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentThresholdWindowDaysRangeRule(
        int min,
        int max) implements ScheduledCommitmentThresholdRule {
    @Override
    public List<String> check(ScheduledCommitmentThreshold item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
