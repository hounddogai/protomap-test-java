package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementCheckpointReports {
    private RemeasurementCheckpointReports() {}

    public static RemeasurementCheckpointReport buildRemeasurementCheckpointReport(String title, List<RemeasurementCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementCheckpointReport(title, totals, counts, clock.now());
    }
}
