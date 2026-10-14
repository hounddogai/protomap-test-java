package com.acme.finance.closeops.reconciliation.checkpoint;

public record PercentSeasonalReconciliationCheckpointAdjuster(
        double percent) implements SeasonalReconciliationCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalReconciliationCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
