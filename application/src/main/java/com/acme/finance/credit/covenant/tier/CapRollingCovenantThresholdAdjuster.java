package com.acme.finance.credit.covenant.tier;

public record CapRollingCovenantThresholdAdjuster(double cap) implements RollingCovenantThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingCovenantThreshold item, double value) {
        return Math.min(value, cap);
    }
}
