package com.acme.finance.revrec.deferral.estimate;

public record CapDeferralForecastAdjuster(double cap) implements DeferralForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralForecast item, double value) {
        return Math.min(value, cap);
    }
}
