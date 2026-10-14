package com.acme.finance.spendctl.policybreach.baseline;

public record CapWeightedPolicyBreachDraftAdjuster(double cap) implements WeightedPolicyBreachDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPolicyBreachDraft item, double value) {
        return Math.min(value, cap);
    }
}
