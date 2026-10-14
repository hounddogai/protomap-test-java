package com.acme.finance.revrec.deferral.estimate;

public record PercentDeferralForecastAdjuster(double percent) implements DeferralForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
