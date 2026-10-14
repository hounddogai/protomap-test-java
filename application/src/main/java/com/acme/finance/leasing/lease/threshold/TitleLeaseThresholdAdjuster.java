package com.acme.finance.leasing.lease.threshold;

import java.util.Map;

public record TitleLeaseThresholdAdjuster(Map<String, Double> factors) implements LeaseThresholdStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LeaseThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
