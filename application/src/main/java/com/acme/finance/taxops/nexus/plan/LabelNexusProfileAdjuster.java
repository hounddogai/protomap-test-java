package com.acme.finance.taxops.nexus.plan;

import java.util.Map;

public record LabelNexusProfileAdjuster(Map<String, Double> factors) implements NexusProfileAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NexusProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
