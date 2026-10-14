package com.acme.finance.spendctl.policybreach.breachforecast;

public record MinimumPolicyBreachProfileAdjuster(double minimum) implements PolicyBreachProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
