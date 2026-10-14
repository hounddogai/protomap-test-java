package com.acme.finance.investor.allocation.rule;

import java.util.Map;

public record CountryRegionalAllocationRuleAdjuster(
        Map<String, Double> factors) implements RegionalAllocationRuleFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RegionalAllocationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
