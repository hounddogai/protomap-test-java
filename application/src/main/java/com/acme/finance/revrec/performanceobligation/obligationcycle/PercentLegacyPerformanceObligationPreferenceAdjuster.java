package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record PercentLegacyPerformanceObligationPreferenceAdjuster(
        double percent) implements LegacyPerformanceObligationPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPerformanceObligationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
