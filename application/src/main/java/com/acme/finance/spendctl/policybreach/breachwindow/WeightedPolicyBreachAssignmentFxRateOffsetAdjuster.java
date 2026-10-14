package com.acme.finance.spendctl.policybreach.breachwindow;

public record WeightedPolicyBreachAssignmentFxRateOffsetAdjuster(
        double weight) implements WeightedPolicyBreachAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(WeightedPolicyBreachAssignment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
