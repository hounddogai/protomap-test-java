package com.acme.finance.cashmgmt.pool.budget;

public record CapPoolBudgetAdjuster(double cap) implements PoolBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolBudget item, double value) {
        return Math.min(value, cap);
    }
}
