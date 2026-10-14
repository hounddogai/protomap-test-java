package com.acme.finance.cashmgmt.sweep.policy;

import java.util.Map;

public record SourcePrimarySweepRuleAdjuster(Map<String, Double> factors) implements PrimarySweepRuleFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PrimarySweepRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
