package com.acme.finance.leasing.lease.slot;

import java.util.Map;

public record SegmentGlobalLeaseExceptionAdjuster(Map<String, Double> factors) implements GlobalLeaseExceptionStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(GlobalLeaseException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
