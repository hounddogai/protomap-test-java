package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredSpendLimitRuleAdjuster(double step) implements TieredSpendLimitRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredSpendLimitRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
