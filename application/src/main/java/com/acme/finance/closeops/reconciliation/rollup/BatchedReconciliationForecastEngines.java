package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedReconciliationForecastEngines {
    private BatchedReconciliationForecastEngines() {}

    public static BatchedReconciliationForecastEngine defaultBatchedReconciliationForecastEngine(Registry flags) {
        return new BatchedReconciliationForecastEngine(
                new ArrayList<>(List.of(
                        new CapBatchedReconciliationForecastAdjuster(8193.0),
                        new BatchedReconciliationForecastDurationMinutesOffsetAdjuster(1.15),
                        new UnitBatchedReconciliationForecastAdjuster(new HashMap<>(Map.of("east", 0.71))),
                        new FlaggedBatchedReconciliationForecastAdjuster(
                                flags,
                                "batched-reconciliation-forecast-regional",
                                -2.3),
                        new RoundingBatchedReconciliationForecastAdjuster(1.0),
                        new TieredBatchedReconciliationForecastAdjuster(
                                new ArrayList<>(List.of(3413.0, 7838.0, 8861.0)),
                                new ArrayList<>(List.of(1.12, 1.08, 1.18))))),
                new ArrayList<>(),
                1.4,
                86012.3);
    }
}
