package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementCycleReports {
    private RemeasurementCycleReports() {}

    public static RemeasurementCycleReport buildRemeasurementCycleReport(String title, List<RemeasurementCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementCycleReport(title, totals, counts, clock.now());
    }
}
