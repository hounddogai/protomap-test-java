package com.acme.finance.leasing.renewal.forecast;

public record PercentManualRenewalForecastAdjuster(double percent) implements ManualRenewalForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualRenewalForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
