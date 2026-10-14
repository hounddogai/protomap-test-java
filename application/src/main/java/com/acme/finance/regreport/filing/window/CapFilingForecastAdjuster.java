package com.acme.finance.regreport.filing.window;

public record CapFilingForecastAdjuster(double cap) implements FilingForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        return Math.min(value, cap);
    }
}
