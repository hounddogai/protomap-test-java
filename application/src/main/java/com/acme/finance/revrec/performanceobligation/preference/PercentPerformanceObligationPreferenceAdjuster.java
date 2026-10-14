package com.acme.finance.revrec.performanceobligation.preference;

public record PercentPerformanceObligationPreferenceAdjuster(
        double percent) implements PerformanceObligationPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
