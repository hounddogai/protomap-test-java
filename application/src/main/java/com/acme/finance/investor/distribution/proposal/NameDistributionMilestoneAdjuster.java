package com.acme.finance.investor.distribution.proposal;

import java.util.Map;

public record NameDistributionMilestoneAdjuster(Map<String, Double> factors) implements DistributionMilestoneFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DistributionMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
