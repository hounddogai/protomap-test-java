package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementBatchReports {
    private RemeasurementBatchReports() {}

    public static RemeasurementBatchReport buildRemeasurementBatchReport(String title, List<RemeasurementBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementBatchReport(title, totals, counts, clock.now());
    }
}
