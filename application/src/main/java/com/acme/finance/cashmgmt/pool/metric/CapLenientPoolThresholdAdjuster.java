package com.acme.finance.cashmgmt.pool.metric;

public record CapLenientPoolThresholdAdjuster(double cap) implements LenientPoolThresholdModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPoolThreshold item, double value) {
        return Math.min(value, cap);
    }
}
