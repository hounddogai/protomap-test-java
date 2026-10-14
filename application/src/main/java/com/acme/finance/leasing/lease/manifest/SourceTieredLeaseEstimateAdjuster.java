package com.acme.finance.leasing.lease.manifest;

import java.util.Map;

public record SourceTieredLeaseEstimateAdjuster(Map<String, Double> factors) implements TieredLeaseEstimateAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TieredLeaseEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
