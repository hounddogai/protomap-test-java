package com.acme.finance.fpna.allocation.mapping;

public record AllocationMappingBudgetOffsetAdjuster(double weight) implements AllocationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(AllocationMapping item, double value) {
        return value + item.getBudget() * weight;
    }
}
