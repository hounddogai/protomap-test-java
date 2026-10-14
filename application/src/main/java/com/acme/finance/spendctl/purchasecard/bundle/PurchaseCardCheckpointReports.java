package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardCheckpointReports {
    private PurchaseCardCheckpointReports() {}

    public static PurchaseCardCheckpointReport buildPurchaseCardCheckpointReport(String title, List<PurchaseCardCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardCheckpointReport(title, totals, counts, clock.now());
    }
}
