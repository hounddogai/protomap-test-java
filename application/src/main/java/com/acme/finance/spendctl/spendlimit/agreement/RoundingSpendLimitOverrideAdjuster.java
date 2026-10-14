package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitOverrideAdjuster(double step) implements SpendLimitOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
