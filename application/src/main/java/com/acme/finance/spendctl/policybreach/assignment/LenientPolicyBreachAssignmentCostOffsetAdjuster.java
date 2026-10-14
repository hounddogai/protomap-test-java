package com.acme.finance.spendctl.policybreach.assignment;

public record LenientPolicyBreachAssignmentCostOffsetAdjuster(
        double weight) implements LenientPolicyBreachAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LenientPolicyBreachAssignment item, double value) {
        return value + item.getCost() * weight;
    }
}
