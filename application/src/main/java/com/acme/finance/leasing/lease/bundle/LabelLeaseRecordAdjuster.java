package com.acme.finance.leasing.lease.bundle;

import java.util.Map;

public record LabelLeaseRecordAdjuster(Map<String, Double> factors) implements LeaseRecordStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LeaseRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
