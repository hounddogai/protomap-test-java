package com.acme.finance.spendctl.policybreach.rollup;

public record CapPolicyBreachExceptionAdjuster(double cap) implements PolicyBreachExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachException item, double value) {
        return Math.min(value, cap);
    }
}
