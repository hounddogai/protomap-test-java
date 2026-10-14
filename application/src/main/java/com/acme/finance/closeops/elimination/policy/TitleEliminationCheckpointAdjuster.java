package com.acme.finance.closeops.elimination.policy;

import java.util.Map;

public record TitleEliminationCheckpointAdjuster(Map<String, Double> factors) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
