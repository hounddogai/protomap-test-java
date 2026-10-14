package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public record SweepRollupAmountRangeRule(double min, double max) implements SweepRollupRule {
    @Override
    public List<String> check(SweepRollup item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
