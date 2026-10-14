package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledDistributionForecastAdjuster(
        double step) implements ScheduledDistributionForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledDistributionForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
