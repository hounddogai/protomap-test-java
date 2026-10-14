package com.acme.finance.cashmgmt.sweep.batch;

import java.util.Map;

public record SourceSweepBatchAdjuster(Map<String, Double> factors) implements SweepBatchStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SweepBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
