package com.acme.finance.spendctl.spendlimit.limitpreference;

public record CapBatchedSpendLimitTargetAdjuster(double cap) implements BatchedSpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedSpendLimitTarget item, double value) {
        return Math.min(value, cap);
    }
}
