package com.acme.finance.investor.distribution.profile;

public record CapScheduledDistributionForecastAdjuster(double cap) implements ScheduledDistributionForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledDistributionForecast item, double value) {
        return Math.min(value, cap);
    }
}
