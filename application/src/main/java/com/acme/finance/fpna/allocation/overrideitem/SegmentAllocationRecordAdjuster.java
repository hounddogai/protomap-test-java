package com.acme.finance.fpna.allocation.overrideitem;

import java.util.Map;

public record SegmentAllocationRecordAdjuster(Map<String, Double> factors) implements AllocationRecordFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
