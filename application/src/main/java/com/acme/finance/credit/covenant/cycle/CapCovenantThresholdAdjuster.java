package com.acme.finance.credit.covenant.cycle;

public record CapCovenantThresholdAdjuster(double cap) implements CovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantThreshold item, double value) {
        return Math.min(value, cap);
    }
}
