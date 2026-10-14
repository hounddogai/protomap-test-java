package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalReconciliationCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalReconciliationCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalReconciliationCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
