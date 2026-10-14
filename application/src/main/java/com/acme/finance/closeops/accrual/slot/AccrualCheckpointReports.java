package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualCheckpointReports {
    private AccrualCheckpointReports() {}

    public static AccrualCheckpointReport buildAccrualCheckpointReport(String title, List<AccrualCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualCheckpointReport(title, totals, counts, clock.now());
    }
}
