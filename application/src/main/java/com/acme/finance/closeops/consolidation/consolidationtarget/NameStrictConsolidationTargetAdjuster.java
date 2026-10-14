package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.Map;

public record NameStrictConsolidationTargetAdjuster(
        Map<String, Double> factors) implements StrictConsolidationTargetAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictConsolidationTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
