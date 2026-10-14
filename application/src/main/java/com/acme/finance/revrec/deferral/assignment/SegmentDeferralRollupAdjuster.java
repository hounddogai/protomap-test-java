package com.acme.finance.revrec.deferral.assignment;

import java.util.Map;

public record SegmentDeferralRollupAdjuster(Map<String, Double> factors) implements DeferralRollupStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DeferralRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
