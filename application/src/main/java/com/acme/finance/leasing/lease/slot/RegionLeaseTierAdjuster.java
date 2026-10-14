package com.acme.finance.leasing.lease.slot;

import java.util.Map;

public record RegionLeaseTierAdjuster(Map<String, Double> factors) implements LeaseTierModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LeaseTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
