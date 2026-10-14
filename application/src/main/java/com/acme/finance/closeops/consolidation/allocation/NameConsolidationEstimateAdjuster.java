package com.acme.finance.closeops.consolidation.allocation;

import java.util.Map;

public record NameConsolidationEstimateAdjuster(Map<String, Double> factors) implements ConsolidationEstimateModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ConsolidationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
