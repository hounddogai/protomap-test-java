package com.acme.finance.spendctl.spendlimit.limitrule;

public record MinimumWeightedSpendLimitRuleAdjuster(double minimum) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
