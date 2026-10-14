package com.acme.finance.credit.covenant.threshold;

public record CapStrictCovenantThresholdAdjuster(double cap) implements StrictCovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictCovenantThreshold item, double value) {
        return Math.min(value, cap);
    }
}
