package com.acme.finance.taxops.nexus.proposal;

import java.util.Map;

public record LocaleNexusEntryAdjuster(Map<String, Double> factors) implements NexusEntryFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(NexusEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
