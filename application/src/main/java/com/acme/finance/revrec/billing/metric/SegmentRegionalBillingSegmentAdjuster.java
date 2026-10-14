package com.acme.finance.revrec.billing.metric;

import java.util.Map;

public record SegmentRegionalBillingSegmentAdjuster(Map<String, Double> factors) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
