package com.acme.finance.fpna.allocation.variance;

import java.util.Map;

public record NameScheduledAllocationDigestAdjuster(
        Map<String, Double> factors) implements ScheduledAllocationDigestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduledAllocationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
