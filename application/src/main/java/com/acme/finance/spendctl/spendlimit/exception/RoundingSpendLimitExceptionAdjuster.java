package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitExceptionAdjuster(double step) implements SpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
