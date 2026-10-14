package com.acme.finance.spendctl.policybreach.overrideitem;

public record MinimumPolicyBreachRecordAdjuster(double minimum) implements PolicyBreachRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
