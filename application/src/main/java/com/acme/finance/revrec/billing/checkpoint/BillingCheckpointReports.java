package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingCheckpointReports {
    private BillingCheckpointReports() {}

    public static BillingCheckpointReport buildBillingCheckpointReport(String title, List<BillingCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BillingCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BillingCheckpointReport(title, totals, counts, clock.now());
    }
}
