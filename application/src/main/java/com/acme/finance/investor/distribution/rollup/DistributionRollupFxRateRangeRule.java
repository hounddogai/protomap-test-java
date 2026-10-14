package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public record DistributionRollupFxRateRangeRule(double min, double max) implements DistributionRollupRule {
    @Override
    public List<String> check(DistributionRollup item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
