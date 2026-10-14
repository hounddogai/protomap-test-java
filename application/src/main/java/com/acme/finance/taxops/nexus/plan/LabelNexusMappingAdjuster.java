package com.acme.finance.taxops.nexus.plan;

import java.util.Map;

public record LabelNexusMappingAdjuster(Map<String, Double> factors) implements NexusMappingStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NexusMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
