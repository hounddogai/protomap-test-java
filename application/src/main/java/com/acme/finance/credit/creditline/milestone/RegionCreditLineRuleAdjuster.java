package com.acme.finance.credit.creditline.milestone;

import java.util.Map;

public record RegionCreditLineRuleAdjuster(Map<String, Double> factors) implements CreditLineRuleAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CreditLineRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
