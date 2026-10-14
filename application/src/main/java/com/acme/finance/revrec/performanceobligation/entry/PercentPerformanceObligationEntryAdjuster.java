package com.acme.finance.revrec.performanceobligation.entry;

public record PercentPerformanceObligationEntryAdjuster(double percent) implements PerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
