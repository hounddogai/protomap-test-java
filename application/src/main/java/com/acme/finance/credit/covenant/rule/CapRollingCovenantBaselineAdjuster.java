package com.acme.finance.credit.covenant.rule;

public record CapRollingCovenantBaselineAdjuster(double cap) implements RollingCovenantBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingCovenantBaseline item, double value) {
        return Math.min(value, cap);
    }
}
