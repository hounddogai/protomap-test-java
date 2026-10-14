package com.acme.finance.taxops.provision.checkpoint;

import java.util.Map;

public record SegmentProvisionTierAdjuster(Map<String, Double> factors) implements ProvisionTierAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ProvisionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
