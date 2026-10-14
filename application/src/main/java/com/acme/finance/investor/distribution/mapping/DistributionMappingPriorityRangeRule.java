package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record DistributionMappingPriorityRangeRule(int min, int max) implements DistributionMappingRule {
    @Override
    public List<String> check(DistributionMapping item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
