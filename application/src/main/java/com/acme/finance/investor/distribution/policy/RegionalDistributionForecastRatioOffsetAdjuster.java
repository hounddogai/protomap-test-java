package com.acme.finance.investor.distribution.policy;

public record RegionalDistributionForecastRatioOffsetAdjuster(
        double weight) implements RegionalDistributionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(RegionalDistributionForecast item, double value) {
        return value + item.getRatio() * weight;
    }
}
