package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;

public record TieredSeasonalReconciliationCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalReconciliationCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalReconciliationCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
