package com.acme.finance.spendctl.policybreach.rollup;

public record CapPolicyBreachRollupAdjuster(double cap) implements PolicyBreachRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachRollup item, double value) {
        return Math.min(value, cap);
    }
}
