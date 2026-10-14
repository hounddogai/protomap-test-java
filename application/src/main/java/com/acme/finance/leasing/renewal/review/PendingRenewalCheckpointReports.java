package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRenewalCheckpointReports {
    private PendingRenewalCheckpointReports() {}

    public static PendingRenewalCheckpointReport buildPendingRenewalCheckpointReport(String title, List<PendingRenewalCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingRenewalCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingRenewalCheckpointReport(title, totals, counts, clock.now());
    }
}
