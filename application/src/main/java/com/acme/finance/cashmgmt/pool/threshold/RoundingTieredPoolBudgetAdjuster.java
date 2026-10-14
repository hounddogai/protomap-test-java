package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPoolBudgetAdjuster(double step) implements TieredPoolBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPoolBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
