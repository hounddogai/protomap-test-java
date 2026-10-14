package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCashPositionManifestReports {
    private PrimaryCashPositionManifestReports() {}

    public static PrimaryCashPositionManifestReport buildPrimaryCashPositionManifestReport(String title, List<PrimaryCashPositionManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryCashPositionManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryCashPositionManifestReport(title, totals, counts, clock.now());
    }
}
