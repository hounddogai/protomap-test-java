package com.acme.finance.spendctl.policybreach.audit;

import java.util.Map;

public record SourcePolicyBreachRuleAdjuster(Map<String, Double> factors) implements PolicyBreachRuleStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PolicyBreachRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
