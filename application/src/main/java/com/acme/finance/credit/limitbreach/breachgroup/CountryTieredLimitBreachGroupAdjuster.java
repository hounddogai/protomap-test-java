package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.Map;

public record CountryTieredLimitBreachGroupAdjuster(
        Map<String, Double> factors) implements TieredLimitBreachGroupModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(TieredLimitBreachGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
