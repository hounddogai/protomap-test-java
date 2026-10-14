package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualManifestReports {
    private AccrualManifestReports() {}

    public static AccrualManifestReport buildAccrualManifestReport(String title, List<AccrualManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualManifestReport(title, totals, counts, clock.now());
    }
}
