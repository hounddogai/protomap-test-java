package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.List;

public record SweepSummaryWindowDaysRangeRule(int min, int max) implements SweepSummaryRule {
    @Override
    public List<String> check(SweepSummary item) {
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
