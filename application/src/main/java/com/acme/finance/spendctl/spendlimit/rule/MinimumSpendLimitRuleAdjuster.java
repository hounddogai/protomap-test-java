package com.acme.finance.spendctl.spendlimit.rule;

public record MinimumSpendLimitRuleAdjuster(double minimum) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
