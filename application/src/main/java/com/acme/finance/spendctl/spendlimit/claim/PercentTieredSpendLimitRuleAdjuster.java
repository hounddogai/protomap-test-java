package com.acme.finance.spendctl.spendlimit.claim;

public record PercentTieredSpendLimitRuleAdjuster(double percent) implements TieredSpendLimitRuleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredSpendLimitRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
