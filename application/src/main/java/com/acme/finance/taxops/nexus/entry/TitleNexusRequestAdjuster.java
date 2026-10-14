package com.acme.finance.taxops.nexus.entry;

import java.util.Map;

public record TitleNexusRequestAdjuster(Map<String, Double> factors) implements NexusRequestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(NexusRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
