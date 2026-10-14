package com.acme.finance.revrec.deferral.mapping;

public record PercentTieredDeferralForecastAdjuster(double percent) implements TieredDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredDeferralForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
