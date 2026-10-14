package com.acme.finance.leasing.lease.checkpoint;

import java.util.Map;

public record NameLeaseWindowAdjuster(Map<String, Double> factors) implements LeaseWindowAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LeaseWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
