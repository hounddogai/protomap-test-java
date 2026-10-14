package com.acme.finance.spendctl.policybreach.batch;

import java.util.Map;

public record NamePolicyBreachBatchAdjuster(Map<String, Double> factors) implements PolicyBreachBatchModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PolicyBreachBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
