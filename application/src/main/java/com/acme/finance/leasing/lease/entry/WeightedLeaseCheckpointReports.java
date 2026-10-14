package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedLeaseCheckpointReports {
    private WeightedLeaseCheckpointReports() {}

    public static WeightedLeaseCheckpointReport buildWeightedLeaseCheckpointReport(String title, List<WeightedLeaseCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedLeaseCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedLeaseCheckpointReport(title, totals, counts, clock.now());
    }
}
