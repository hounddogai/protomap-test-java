package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record AllocationMetricScoreRangeRule(double min, double max) implements AllocationMetricRule {
    @Override
    public List<String> check(AllocationMetric item) {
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
