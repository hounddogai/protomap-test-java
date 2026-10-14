package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record LegacyPerformanceObligationPreferencePrincipalOffsetAdjuster(
        double weight) implements LegacyPerformanceObligationPreferenceModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(LegacyPerformanceObligationPreference item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
