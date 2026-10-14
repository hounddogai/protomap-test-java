package com.acme.finance.spendctl.spendlimit.proposal;

public record CapPrimarySpendLimitTargetAdjuster(double cap) implements PrimarySpendLimitTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimarySpendLimitTarget item, double value) {
        return Math.min(value, cap);
    }
}
