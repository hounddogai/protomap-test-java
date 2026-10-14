package com.acme.finance.closeops.elimination.entry;

import java.util.Map;

public record LabelCappedEliminationCheckpointAdjuster(
        Map<String, Double> factors) implements CappedEliminationCheckpointStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedEliminationCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
