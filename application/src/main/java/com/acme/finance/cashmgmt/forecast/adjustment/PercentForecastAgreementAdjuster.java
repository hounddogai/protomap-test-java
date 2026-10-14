package com.acme.finance.cashmgmt.forecast.adjustment;

public record PercentForecastAgreementAdjuster(double percent) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
