package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRemeasurementSnapshotReports {
    private FallbackRemeasurementSnapshotReports() {}

    public static FallbackRemeasurementSnapshotReport buildFallbackRemeasurementSnapshotReport(String title, List<FallbackRemeasurementSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackRemeasurementSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackRemeasurementSnapshotReport(title, totals, counts, clock.now());
    }
}
