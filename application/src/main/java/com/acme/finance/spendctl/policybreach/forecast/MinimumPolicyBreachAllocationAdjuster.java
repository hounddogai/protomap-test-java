package com.acme.finance.spendctl.policybreach.forecast;

public record MinimumPolicyBreachAllocationAdjuster(double minimum) implements PolicyBreachAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
