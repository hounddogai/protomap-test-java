package com.acme.finance.spendctl.policybreach.rollup;

import java.util.Map;

public record LabelPolicyBreachExceptionAdjuster(Map<String, Double> factors) implements PolicyBreachExceptionModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PolicyBreachException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
