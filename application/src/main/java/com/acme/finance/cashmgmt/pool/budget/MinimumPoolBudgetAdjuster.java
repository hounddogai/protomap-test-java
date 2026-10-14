package com.acme.finance.cashmgmt.pool.budget;

public record MinimumPoolBudgetAdjuster(double minimum) implements PoolBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
