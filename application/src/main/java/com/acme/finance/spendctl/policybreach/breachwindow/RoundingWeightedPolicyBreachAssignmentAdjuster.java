package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPolicyBreachAssignmentAdjuster(
        double step) implements WeightedPolicyBreachAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPolicyBreachAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
