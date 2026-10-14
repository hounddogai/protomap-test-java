package com.acme.finance.spendctl.spendlimit.limitexception;

public record CapStrictSpendLimitExceptionAdjuster(double cap) implements StrictSpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictSpendLimitException item, double value) {
        return Math.min(value, cap);
    }
}
