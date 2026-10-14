package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalReconciliationCheckpointAdjuster(
        double step) implements SeasonalReconciliationCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalReconciliationCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
