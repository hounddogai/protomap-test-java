package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitRuleAdjuster(double step) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
