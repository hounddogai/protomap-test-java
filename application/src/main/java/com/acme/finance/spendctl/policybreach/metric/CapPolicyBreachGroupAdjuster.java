package com.acme.finance.spendctl.policybreach.metric;

public record CapPolicyBreachGroupAdjuster(double cap) implements PolicyBreachGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachGroup item, double value) {
        return Math.min(value, cap);
    }
}
