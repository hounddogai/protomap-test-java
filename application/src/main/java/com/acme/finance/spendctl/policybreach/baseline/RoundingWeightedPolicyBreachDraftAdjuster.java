package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPolicyBreachDraftAdjuster(double step) implements WeightedPolicyBreachDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPolicyBreachDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
