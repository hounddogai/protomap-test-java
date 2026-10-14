package com.acme.finance.closeops.elimination.policy;

import java.util.List;

public record TieredEliminationCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
