package com.acme.finance.spendctl.spendlimit.claim;

public record CapTieredSpendLimitRuleAdjuster(double cap) implements TieredSpendLimitRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredSpendLimitRule item, double value) {
        return Math.min(value, cap);
    }
}
