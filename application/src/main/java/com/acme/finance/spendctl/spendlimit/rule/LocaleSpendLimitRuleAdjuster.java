package com.acme.finance.spendctl.spendlimit.rule;

import java.util.Map;

public record LocaleSpendLimitRuleAdjuster(Map<String, Double> factors) implements SpendLimitRuleModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SpendLimitRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
