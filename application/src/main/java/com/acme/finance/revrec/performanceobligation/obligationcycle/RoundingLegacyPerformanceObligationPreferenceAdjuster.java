package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyPerformanceObligationPreferenceAdjuster(
        double step) implements LegacyPerformanceObligationPreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyPerformanceObligationPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
