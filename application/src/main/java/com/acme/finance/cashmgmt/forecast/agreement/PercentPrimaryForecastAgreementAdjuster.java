package com.acme.finance.cashmgmt.forecast.agreement;

public record PercentPrimaryForecastAgreementAdjuster(double percent) implements PrimaryForecastAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryForecastAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
