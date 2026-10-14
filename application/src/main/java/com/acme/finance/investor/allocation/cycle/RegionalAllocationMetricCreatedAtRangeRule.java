package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationMetricCreatedAtRangeRule(int min, int max) implements RegionalAllocationMetricRule {
    @Override
    public List<String> check(RegionalAllocationMetric item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
