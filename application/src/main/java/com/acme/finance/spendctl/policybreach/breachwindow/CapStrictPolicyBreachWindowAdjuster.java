package com.acme.finance.spendctl.policybreach.breachwindow;

public record CapStrictPolicyBreachWindowAdjuster(double cap) implements StrictPolicyBreachWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPolicyBreachWindow item, double value) {
        return Math.min(value, cap);
    }
}
