package com.acme.finance.closeops.elimination.segment;

import java.util.Map;

public record TitleLegacyEliminationRollupAdjuster(Map<String, Double> factors) implements LegacyEliminationRollupStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyEliminationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
