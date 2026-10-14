package com.acme.finance.revrec.performanceobligation.entry;

public record CapPerformanceObligationEntryAdjuster(double cap) implements PerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationEntry item, double value) {
        return Math.min(value, cap);
    }
}
