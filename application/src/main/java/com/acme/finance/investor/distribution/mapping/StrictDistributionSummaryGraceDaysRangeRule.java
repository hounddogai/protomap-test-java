package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionSummaryGraceDaysRangeRule(int min, int max) implements StrictDistributionSummaryRule {
    @Override
    public List<String> check(StrictDistributionSummary item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
