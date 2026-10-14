package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionEstimateWeightRangeRule(
        double min,
        double max) implements LegacyDistributionEstimateRule {
    @Override
    public List<String> check(LegacyDistributionEstimate item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
