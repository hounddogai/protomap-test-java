package com.acme.finance.investor.distribution.policy;

public record CapRegionalDistributionForecastAdjuster(double cap) implements RegionalDistributionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalDistributionForecast item, double value) {
        return Math.min(value, cap);
    }
}
