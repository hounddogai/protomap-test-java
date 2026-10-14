package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalReconciliationCheckpointEngines {
    private SeasonalReconciliationCheckpointEngines() {}

    public static SeasonalReconciliationCheckpointEngine defaultSeasonalReconciliationCheckpointEngine(Registry flags) {
        return new SeasonalReconciliationCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapSeasonalReconciliationCheckpointAdjuster(4186.0),
                        new TieredSeasonalReconciliationCheckpointAdjuster(
                                new ArrayList<>(List.of(1401.0, 5391.0, 6753.0)),
                                new ArrayList<>(List.of(0.84, 1.11, 1.13))),
                        new FlaggedSeasonalReconciliationCheckpointAdjuster(
                                flags,
                                "seasonal-reconciliation-checkpoint-tiered",
                                -5.8),
                        new PercentSeasonalReconciliationCheckpointAdjuster(0.7),
                        new RoundingSeasonalReconciliationCheckpointAdjuster(1.0))),
                new ArrayList<>(),
                2.8,
                55971.9);
    }
}
