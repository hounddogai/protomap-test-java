package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredDistributionBudgetAdjuster(double step) implements TieredDistributionBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredDistributionBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
