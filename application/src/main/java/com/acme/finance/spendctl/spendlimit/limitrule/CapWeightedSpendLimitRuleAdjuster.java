package com.acme.finance.spendctl.spendlimit.limitrule;

public record CapWeightedSpendLimitRuleAdjuster(double cap) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        return Math.min(value, cap);
    }
}
