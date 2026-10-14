package com.acme.finance.spendctl.spendlimit.claim;

public record MinimumTieredSpendLimitRuleAdjuster(double minimum) implements TieredSpendLimitRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredSpendLimitRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
