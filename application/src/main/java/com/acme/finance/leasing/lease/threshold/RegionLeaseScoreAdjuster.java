package com.acme.finance.leasing.lease.threshold;

import java.util.Map;

public record RegionLeaseScoreAdjuster(Map<String, Double> factors) implements LeaseScoreAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LeaseScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
