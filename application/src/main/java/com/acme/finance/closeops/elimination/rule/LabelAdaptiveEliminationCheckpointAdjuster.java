package com.acme.finance.closeops.elimination.rule;

import java.util.Map;

public record LabelAdaptiveEliminationCheckpointAdjuster(
        Map<String, Double> factors) implements AdaptiveEliminationCheckpointFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveEliminationCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
