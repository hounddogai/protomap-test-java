package com.acme.finance.fpna.allocation.estimate;

import java.util.Map;

public record RegionAllocationSegmentAdjuster(Map<String, Double> factors) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
