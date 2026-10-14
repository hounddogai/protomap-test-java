package com.acme.finance.spendctl.spendlimit.agreement;

public record CapSpendLimitOverrideAdjuster(double cap) implements SpendLimitOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitOverride item, double value) {
        return Math.min(value, cap);
    }
}
