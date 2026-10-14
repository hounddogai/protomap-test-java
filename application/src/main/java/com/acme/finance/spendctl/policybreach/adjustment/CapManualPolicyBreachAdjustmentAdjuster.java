package com.acme.finance.spendctl.policybreach.adjustment;

public record CapManualPolicyBreachAdjustmentAdjuster(double cap) implements ManualPolicyBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPolicyBreachAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
