package com.acme.finance.spendctl.policybreach.breachforecast;

public record CapPolicyBreachProfileAdjuster(double cap) implements PolicyBreachProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachProfile item, double value) {
        return Math.min(value, cap);
    }
}
