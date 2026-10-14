package com.acme.finance.investor.distribution.snapshot;

public record PercentTieredDistributionBudgetAdjuster(double percent) implements TieredDistributionBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredDistributionBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
