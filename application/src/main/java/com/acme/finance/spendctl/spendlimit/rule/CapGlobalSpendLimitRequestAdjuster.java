package com.acme.finance.spendctl.spendlimit.rule;

public record CapGlobalSpendLimitRequestAdjuster(double cap) implements GlobalSpendLimitRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalSpendLimitRequest item, double value) {
        return Math.min(value, cap);
    }
}
