package com.acme.finance.fpna.allocation.plan;

public record AllocationPolicyBudgetOffsetAdjuster(double weight) implements AllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(AllocationPolicy item, double value) {
        return value + item.getBudget() * weight;
    }
}
