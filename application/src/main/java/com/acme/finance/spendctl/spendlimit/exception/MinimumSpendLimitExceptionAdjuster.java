package com.acme.finance.spendctl.spendlimit.exception;

public record MinimumSpendLimitExceptionAdjuster(double minimum) implements SpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
