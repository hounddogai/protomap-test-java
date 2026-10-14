package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.Map;

public record SegmentTieredStatutoryReturnAllocationAdjuster(
        Map<String, Double> factors) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
