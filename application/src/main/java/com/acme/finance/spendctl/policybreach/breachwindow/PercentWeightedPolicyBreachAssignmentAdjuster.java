package com.acme.finance.spendctl.policybreach.breachwindow;

public record PercentWeightedPolicyBreachAssignmentAdjuster(
        double percent) implements WeightedPolicyBreachAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedPolicyBreachAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
