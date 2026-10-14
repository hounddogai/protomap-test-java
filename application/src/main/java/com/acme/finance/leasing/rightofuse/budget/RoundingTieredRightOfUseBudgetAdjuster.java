package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredRightOfUseBudgetAdjuster(double step) implements TieredRightOfUseBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredRightOfUseBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
