package com.acme.finance.cashmgmt.pool.threshold;

public record PercentTieredPoolBudgetAdjuster(double percent) implements TieredPoolBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPoolBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
