package com.acme.finance.spendctl.policybreach.baseline;

public record MinimumWeightedPolicyBreachDraftAdjuster(double minimum) implements WeightedPolicyBreachDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPolicyBreachDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
