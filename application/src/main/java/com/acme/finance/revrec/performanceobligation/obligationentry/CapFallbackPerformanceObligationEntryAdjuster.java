package com.acme.finance.revrec.performanceobligation.obligationentry;

public record CapFallbackPerformanceObligationEntryAdjuster(
        double cap) implements FallbackPerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPerformanceObligationEntry item, double value) {
        return Math.min(value, cap);
    }
}
