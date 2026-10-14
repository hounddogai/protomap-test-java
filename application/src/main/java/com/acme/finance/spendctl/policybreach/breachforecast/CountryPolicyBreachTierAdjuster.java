package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.Map;

public record CountryPolicyBreachTierAdjuster(Map<String, Double> factors) implements PolicyBreachTierModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PolicyBreachTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
