package com.acme.finance.revrec.performanceobligation.obligationentry;

public record PercentFallbackPerformanceObligationEntryAdjuster(
        double percent) implements FallbackPerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPerformanceObligationEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
