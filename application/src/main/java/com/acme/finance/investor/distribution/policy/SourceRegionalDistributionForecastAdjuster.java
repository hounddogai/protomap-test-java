package com.acme.finance.investor.distribution.policy;

import java.util.Map;

public record SourceRegionalDistributionForecastAdjuster(
        Map<String, Double> factors) implements RegionalDistributionForecastAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RegionalDistributionForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
