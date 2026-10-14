package com.acme.finance.investor.distribution.snapshot;

public record CapTieredDistributionBudgetAdjuster(double cap) implements TieredDistributionBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredDistributionBudget item, double value) {
        return Math.min(value, cap);
    }
}
