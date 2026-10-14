package com.acme.finance.taxops.nexus.checkpoint;

import java.util.Map;

public record SegmentTieredNexusEstimateAdjuster(Map<String, Double> factors) implements TieredNexusEstimateFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(TieredNexusEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
