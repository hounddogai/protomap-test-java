package com.acme.finance.credit.covenant.preference;

public record CapManualCovenantTierAdjuster(double cap) implements ManualCovenantTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualCovenantTier item, double value) {
        return Math.min(value, cap);
    }
}
