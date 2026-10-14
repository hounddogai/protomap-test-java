package com.acme.finance.spendctl.policybreach.plan;

public record MinimumBatchedPolicyBreachOverrideAdjuster(double minimum) implements BatchedPolicyBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPolicyBreachOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
