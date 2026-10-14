package com.acme.finance.cashmgmt.pool.budget;

public record PoolBudgetWeightOffsetAdjuster(double weight) implements PoolBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(PoolBudget item, double value) {
        return value + item.getWeight() * weight;
    }
}
