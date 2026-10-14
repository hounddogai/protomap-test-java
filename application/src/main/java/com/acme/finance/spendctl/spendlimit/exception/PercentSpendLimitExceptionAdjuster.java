package com.acme.finance.spendctl.spendlimit.exception;

public record PercentSpendLimitExceptionAdjuster(double percent) implements SpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
