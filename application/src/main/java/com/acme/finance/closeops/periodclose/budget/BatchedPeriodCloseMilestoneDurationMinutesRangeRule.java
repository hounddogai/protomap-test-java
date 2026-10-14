package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseMilestoneDurationMinutesRangeRule(
        int min,
        int max) implements BatchedPeriodCloseMilestoneRule {
    @Override
    public List<String> check(BatchedPeriodCloseMilestone item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
