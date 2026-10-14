package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalDistributionForecastAdjuster(
        double step) implements RegionalDistributionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalDistributionForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
