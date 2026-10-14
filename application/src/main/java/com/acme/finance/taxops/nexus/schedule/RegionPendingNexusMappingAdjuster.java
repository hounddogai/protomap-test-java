package com.acme.finance.taxops.nexus.schedule;

import java.util.Map;

public record RegionPendingNexusMappingAdjuster(Map<String, Double> factors) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
