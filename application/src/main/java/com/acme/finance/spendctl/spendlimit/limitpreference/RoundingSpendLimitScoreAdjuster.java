package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitScoreAdjuster(double step) implements SpendLimitScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
