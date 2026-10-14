package com.acme.finance.spendctl.policybreach.rollup;

public record MinimumPolicyBreachRollupAdjuster(double minimum) implements PolicyBreachRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
