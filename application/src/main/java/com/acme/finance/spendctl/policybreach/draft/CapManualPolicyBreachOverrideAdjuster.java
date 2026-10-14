package com.acme.finance.spendctl.policybreach.draft;

public record CapManualPolicyBreachOverrideAdjuster(double cap) implements ManualPolicyBreachOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPolicyBreachOverride item, double value) {
        return Math.min(value, cap);
    }
}
