package com.acme.finance.spendctl.policybreach.draft;

public record MinimumManualPolicyBreachOverrideAdjuster(double minimum) implements ManualPolicyBreachOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPolicyBreachOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
