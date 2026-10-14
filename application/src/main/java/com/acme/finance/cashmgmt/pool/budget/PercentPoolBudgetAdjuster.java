package com.acme.finance.cashmgmt.pool.budget;

public record PercentPoolBudgetAdjuster(double percent) implements PoolBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
