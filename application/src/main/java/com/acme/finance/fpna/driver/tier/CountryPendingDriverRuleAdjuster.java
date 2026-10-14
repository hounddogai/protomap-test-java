package com.acme.finance.fpna.driver.tier;

import java.util.Map;

public record CountryPendingDriverRuleAdjuster(Map<String, Double> factors) implements PendingDriverRuleStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PendingDriverRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
