package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveFilingManifestReports {
    private AdaptiveFilingManifestReports() {}

    public static AdaptiveFilingManifestReport buildAdaptiveFilingManifestReport(String title, List<AdaptiveFilingManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveFilingManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveFilingManifestReport(title, totals, counts, clock.now());
    }
}
