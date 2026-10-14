package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementLedgerReports {
    private RemeasurementLedgerReports() {}

    public static RemeasurementLedgerReport buildRemeasurementLedgerReport(String title, List<RemeasurementLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementLedgerReport(title, totals, counts, clock.now());
    }
}
