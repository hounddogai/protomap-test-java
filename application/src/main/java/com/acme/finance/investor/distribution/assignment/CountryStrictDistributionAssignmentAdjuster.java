package com.acme.finance.investor.distribution.assignment;

import java.util.Map;

public record CountryStrictDistributionAssignmentAdjuster(
        Map<String, Double> factors) implements StrictDistributionAssignmentFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(StrictDistributionAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
