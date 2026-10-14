package com.acme.finance.leasing.lease.checkpoint;

import java.util.Map;

public record NameLeaseCheckpointAdjuster(Map<String, Double> factors) implements LeaseCheckpointModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LeaseCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
