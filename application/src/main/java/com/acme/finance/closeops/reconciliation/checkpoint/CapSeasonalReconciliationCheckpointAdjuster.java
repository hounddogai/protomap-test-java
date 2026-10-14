package com.acme.finance.closeops.reconciliation.checkpoint;

public record CapSeasonalReconciliationCheckpointAdjuster(double cap) implements SeasonalReconciliationCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalReconciliationCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
