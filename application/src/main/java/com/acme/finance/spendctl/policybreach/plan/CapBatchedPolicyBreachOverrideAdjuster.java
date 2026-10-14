package com.acme.finance.spendctl.policybreach.plan;

public record CapBatchedPolicyBreachOverrideAdjuster(double cap) implements BatchedPolicyBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPolicyBreachOverride item, double value) {
        return Math.min(value, cap);
    }
}
