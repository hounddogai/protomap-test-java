package com.acme.finance.taxops.filing.filingforecast;

public record CapPendingFilingForecastAdjuster(double cap) implements PendingFilingForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingFilingForecast item, double value) {
        return Math.min(value, cap);
    }
}
