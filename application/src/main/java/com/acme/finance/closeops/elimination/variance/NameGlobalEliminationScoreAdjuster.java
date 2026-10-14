package com.acme.finance.closeops.elimination.variance;

import java.util.Map;

public record NameGlobalEliminationScoreAdjuster(Map<String, Double> factors) implements GlobalEliminationScoreFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalEliminationScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
