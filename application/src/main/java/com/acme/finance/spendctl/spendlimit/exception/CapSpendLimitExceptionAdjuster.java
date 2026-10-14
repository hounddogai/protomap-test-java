package com.acme.finance.spendctl.spendlimit.exception;

public record CapSpendLimitExceptionAdjuster(double cap) implements SpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitException item, double value) {
        return Math.min(value, cap);
    }
}
