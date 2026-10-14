package com.acme.finance.regreport.filing.window;

public record PercentFilingForecastAdjuster(double percent) implements FilingForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
