package com.acme.finance.investor.distribution.profile;

import java.util.Map;

public record TitleGlobalDistributionProfileAdjuster(
        Map<String, Double> factors) implements GlobalDistributionProfileStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalDistributionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
