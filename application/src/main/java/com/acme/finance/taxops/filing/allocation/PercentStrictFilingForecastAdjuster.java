package com.acme.finance.taxops.filing.allocation;

public record PercentStrictFilingForecastAdjuster(double percent) implements StrictFilingForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictFilingForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
