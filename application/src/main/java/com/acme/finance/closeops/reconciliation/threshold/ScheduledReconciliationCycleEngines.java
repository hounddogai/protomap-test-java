package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationCycleEngines {
    private ScheduledReconciliationCycleEngines() {}

    public static ScheduledReconciliationCycleEngine defaultScheduledReconciliationCycleEngine() {
        return new ScheduledReconciliationCycleEngine(
                new ArrayList<>(List.of(
                        new ScheduledReconciliationCycleWeightOffsetAdjuster(0.75),
                        new MinimumScheduledReconciliationCycleAdjuster(44.3),
                        new TieredScheduledReconciliationCycleAdjuster(
                                new ArrayList<>(List.of(2277.0, 5820.0)),
                                new ArrayList<>(List.of(1.2, 1.13))),
                        new CapScheduledReconciliationCycleAdjuster(49787.0))),
                new ArrayList<>(),
                4.5,
                18626.2);
    }
}
