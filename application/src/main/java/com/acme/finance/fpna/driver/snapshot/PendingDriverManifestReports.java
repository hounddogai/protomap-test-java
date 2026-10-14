package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingDriverManifestReports {
    private PendingDriverManifestReports() {}

    public static PendingDriverManifestReport buildPendingDriverManifestReport(String title, List<PendingDriverManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingDriverManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingDriverManifestReport(title, totals, counts, clock.now());
    }
}
