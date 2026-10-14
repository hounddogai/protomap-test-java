package com.acme.finance.closeops.consolidation.bundle;

import java.util.Map;

public record SegmentConsolidationBundleAdjuster(Map<String, Double> factors) implements ConsolidationBundleModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ConsolidationBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
