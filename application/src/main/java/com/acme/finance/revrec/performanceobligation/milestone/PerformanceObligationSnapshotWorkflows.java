package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationSnapshotWorkflows {
    private PerformanceObligationSnapshotWorkflows() {}

    public static PerformanceObligationSnapshotManager newPerformanceObligationSnapshotManager(PerformanceObligationSnapshotStore store, Clock clock) {
        return new PerformanceObligationSnapshotManager(
                store,
                PerformanceObligationSnapshotRules.defaultPerformanceObligationSnapshotValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationSnapshotEngines.defaultPerformanceObligationSnapshotEngine());
    }
}
