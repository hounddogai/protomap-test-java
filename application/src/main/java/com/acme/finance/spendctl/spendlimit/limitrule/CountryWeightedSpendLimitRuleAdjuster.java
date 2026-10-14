package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.Map;

public record CountryWeightedSpendLimitRuleAdjuster(Map<String, Double> factors) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
