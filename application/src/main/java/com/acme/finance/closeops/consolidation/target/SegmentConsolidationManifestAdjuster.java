package com.acme.finance.closeops.consolidation.target;

import java.util.Map;

public record SegmentConsolidationManifestAdjuster(
        Map<String, Double> factors) implements ConsolidationManifestAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ConsolidationManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
