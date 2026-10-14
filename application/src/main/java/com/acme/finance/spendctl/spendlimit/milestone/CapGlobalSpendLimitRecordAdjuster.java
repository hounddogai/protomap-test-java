package com.acme.finance.spendctl.spendlimit.milestone;

public record CapGlobalSpendLimitRecordAdjuster(double cap) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        return Math.min(value, cap);
    }
}
