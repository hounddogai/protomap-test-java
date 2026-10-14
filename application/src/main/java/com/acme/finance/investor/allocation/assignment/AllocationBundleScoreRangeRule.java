package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationBundleScoreRangeRule(double min, double max) implements AllocationBundleRule {
    @Override
    public List<String> check(AllocationBundle item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
