package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementRequestReports {
    private RemeasurementRequestReports() {}

    public static RemeasurementRequestReport buildRemeasurementRequestReport(String title, List<RemeasurementRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementRequestReport(title, totals, counts, clock.now());
    }
}
