package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.Map;

public record TitleConsolidationThresholdAdjuster(
        Map<String, Double> factors) implements ConsolidationThresholdAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ConsolidationThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
