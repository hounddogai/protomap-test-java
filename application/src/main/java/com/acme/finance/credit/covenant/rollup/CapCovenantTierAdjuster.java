package com.acme.finance.credit.covenant.rollup;

public record CapCovenantTierAdjuster(double cap) implements CovenantTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantTier item, double value) {
        return Math.min(value, cap);
    }
}
