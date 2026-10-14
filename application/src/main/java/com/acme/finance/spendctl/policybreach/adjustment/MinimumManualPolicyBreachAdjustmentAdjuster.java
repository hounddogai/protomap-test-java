package com.acme.finance.spendctl.policybreach.adjustment;

public record MinimumManualPolicyBreachAdjustmentAdjuster(double minimum) implements ManualPolicyBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPolicyBreachAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
