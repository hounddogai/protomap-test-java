package com.acme.finance.spendctl.policybreach.breachforecast;

public record CapPolicyBreachTierAdjuster(double cap) implements PolicyBreachTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachTier item, double value) {
        return Math.min(value, cap);
    }
}
