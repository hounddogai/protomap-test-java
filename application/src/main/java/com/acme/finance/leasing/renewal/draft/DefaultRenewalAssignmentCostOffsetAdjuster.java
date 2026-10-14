package com.acme.finance.leasing.renewal.draft;

public record DefaultRenewalAssignmentCostOffsetAdjuster(double weight) implements DefaultRenewalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(DefaultRenewalAssignment item, double value) {
        return value + item.getCost() * weight;
    }
}
