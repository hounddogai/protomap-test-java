package com.acme.finance.taxops.filing.filingforecast;

public record PercentPendingFilingForecastAdjuster(double percent) implements PendingFilingForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingFilingForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
