package com.acme.finance.spendctl.policybreach.rollup;

public record WeightedPolicyBreachMappingStartsAtOffsetAdjuster(
        double weight) implements WeightedPolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(WeightedPolicyBreachMapping item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
