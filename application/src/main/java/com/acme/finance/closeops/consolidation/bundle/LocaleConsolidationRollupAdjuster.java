package com.acme.finance.closeops.consolidation.bundle;

import java.util.Map;

public record LocaleConsolidationRollupAdjuster(Map<String, Double> factors) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
