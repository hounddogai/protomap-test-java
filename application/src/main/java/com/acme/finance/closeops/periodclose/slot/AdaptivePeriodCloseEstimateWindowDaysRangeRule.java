package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseEstimateWindowDaysRangeRule(
        int min,
        int max) implements AdaptivePeriodCloseEstimateRule {
    @Override
    public List<String> check(AdaptivePeriodCloseEstimate item) {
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
