package com.acme.finance.leasing.lease.preference;

import java.util.Map;

public record NameLeaseSnapshotAdjuster(Map<String, Double> factors) implements LeaseSnapshotFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LeaseSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
