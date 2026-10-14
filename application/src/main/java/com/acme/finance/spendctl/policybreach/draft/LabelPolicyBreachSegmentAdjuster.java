package com.acme.finance.spendctl.policybreach.draft;

import java.util.Map;

public record LabelPolicyBreachSegmentAdjuster(Map<String, Double> factors) implements PolicyBreachSegmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PolicyBreachSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
