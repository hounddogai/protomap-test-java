package com.acme.finance.leasing.renewal.entry;

public record CapRenewalForecastAdjuster(double cap) implements RenewalForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalForecast item, double value) {
        return Math.min(value, cap);
    }
}
