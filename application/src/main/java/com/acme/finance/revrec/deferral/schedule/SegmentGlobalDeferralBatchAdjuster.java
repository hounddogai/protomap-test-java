package com.acme.finance.revrec.deferral.schedule;

import java.util.Map;

public record SegmentGlobalDeferralBatchAdjuster(Map<String, Double> factors) implements GlobalDeferralBatchAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(GlobalDeferralBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
