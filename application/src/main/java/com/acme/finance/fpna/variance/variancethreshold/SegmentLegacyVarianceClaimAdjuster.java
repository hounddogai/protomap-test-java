package com.acme.finance.fpna.variance.variancethreshold;

import java.util.Map;

public record SegmentLegacyVarianceClaimAdjuster(Map<String, Double> factors) implements LegacyVarianceClaimFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LegacyVarianceClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
