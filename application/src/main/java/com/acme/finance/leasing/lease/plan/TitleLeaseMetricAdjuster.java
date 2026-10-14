package com.acme.finance.leasing.lease.plan;

import java.util.Map;

public record TitleLeaseMetricAdjuster(Map<String, Double> factors) implements LeaseMetricStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LeaseMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
