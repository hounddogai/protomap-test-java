package com.acme.finance.spendctl.spendlimit.rule;

public record PercentSpendLimitRuleAdjuster(double percent) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
