package com.acme.finance.spendctl.spendlimit.rule;

public record CapSpendLimitRuleAdjuster(double cap) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        return Math.min(value, cap);
    }
}
