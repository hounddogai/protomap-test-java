package com.acme.finance.leasing.remeasurement.allocation;

import java.util.Map;

public record SourceRemeasurementAllocationAdjuster(
        Map<String, Double> factors) implements RemeasurementAllocationAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RemeasurementAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
