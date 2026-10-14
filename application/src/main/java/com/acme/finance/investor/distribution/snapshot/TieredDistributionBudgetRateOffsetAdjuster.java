package com.acme.finance.investor.distribution.snapshot;

public record TieredDistributionBudgetRateOffsetAdjuster(double weight) implements TieredDistributionBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(TieredDistributionBudget item, double value) {
        return value + item.getRate() * weight;
    }
}
