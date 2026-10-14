package com.acme.finance.spendctl.spendlimit.target;

public record CapSpendLimitTargetAdjuster(double cap) implements SpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitTarget item, double value) {
        return Math.min(value, cap);
    }
}
