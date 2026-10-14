package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record PercentPrimarySweepForecastAdjuster(double percent) implements PrimarySweepForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimarySweepForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
