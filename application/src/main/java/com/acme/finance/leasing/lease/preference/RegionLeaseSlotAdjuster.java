package com.acme.finance.leasing.lease.preference;

import java.util.Map;

public record RegionLeaseSlotAdjuster(Map<String, Double> factors) implements LeaseSlotModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LeaseSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
