package com.acme.finance.investor.allocation.allocationvariance;

import java.util.Map;

public record RegionFallbackAllocationForecastAdjuster(
        Map<String, Double> factors) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
