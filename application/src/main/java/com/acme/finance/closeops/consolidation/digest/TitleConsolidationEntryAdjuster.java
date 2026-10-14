package com.acme.finance.closeops.consolidation.digest;

import java.util.Map;

public record TitleConsolidationEntryAdjuster(Map<String, Double> factors) implements ConsolidationEntryFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ConsolidationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
