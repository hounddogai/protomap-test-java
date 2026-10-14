package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseAllocationExpiresAtRangeRule(
        int min,
        int max) implements SeasonalPeriodCloseAllocationRule {
    @Override
    public List<String> check(SeasonalPeriodCloseAllocation item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
