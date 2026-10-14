package com.acme.finance.credit.covenant.metric;

import java.util.Map;

public record TitleCovenantRuleAdjuster(Map<String, Double> factors) implements CovenantRuleStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CovenantRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
