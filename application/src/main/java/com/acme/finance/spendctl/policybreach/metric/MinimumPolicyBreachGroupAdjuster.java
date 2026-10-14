package com.acme.finance.spendctl.policybreach.metric;

public record MinimumPolicyBreachGroupAdjuster(double minimum) implements PolicyBreachGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
