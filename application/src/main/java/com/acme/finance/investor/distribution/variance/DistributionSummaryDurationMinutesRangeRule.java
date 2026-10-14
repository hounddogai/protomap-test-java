package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionSummaryDurationMinutesRangeRule(int min, int max) implements DistributionSummaryRule {
    @Override
    public List<String> check(DistributionSummary item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
