package com.acme.finance.taxops.nexus.budget;

import java.util.Map;

public record SegmentNexusQuotaAdjuster(Map<String, Double> factors) implements NexusQuotaFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(NexusQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
