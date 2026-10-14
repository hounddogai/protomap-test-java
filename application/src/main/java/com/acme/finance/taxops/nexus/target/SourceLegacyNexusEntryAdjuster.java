package com.acme.finance.taxops.nexus.target;

import java.util.Map;

public record SourceLegacyNexusEntryAdjuster(Map<String, Double> factors) implements LegacyNexusEntryFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LegacyNexusEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
