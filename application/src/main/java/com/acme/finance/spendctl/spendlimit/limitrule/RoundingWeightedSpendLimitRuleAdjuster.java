package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedSpendLimitRuleAdjuster(double step) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
