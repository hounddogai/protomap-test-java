package com.acme.finance.spendctl.policybreach.metric;

import java.util.Map;

public record SourcePolicyBreachGroupAdjuster(Map<String, Double> factors) implements PolicyBreachGroupStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PolicyBreachGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
