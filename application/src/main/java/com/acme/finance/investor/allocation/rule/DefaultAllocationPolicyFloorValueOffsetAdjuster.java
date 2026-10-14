package com.acme.finance.investor.allocation.rule;

public record DefaultAllocationPolicyFloorValueOffsetAdjuster(double weight) implements DefaultAllocationPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(DefaultAllocationPolicy item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
