package com.acme.finance.taxops.nexus.score;

import java.util.Map;

public record TitlePendingNexusEntryAdjuster(Map<String, Double> factors) implements PendingNexusEntryFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingNexusEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
