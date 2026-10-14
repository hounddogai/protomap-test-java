package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionVarianceRatioRangeRule(
        double min,
        double max) implements RollingDistributionVarianceRule {
    @Override
    public List<String> check(RollingDistributionVariance item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
