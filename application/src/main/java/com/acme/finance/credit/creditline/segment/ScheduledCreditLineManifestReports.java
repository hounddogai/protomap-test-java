package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCreditLineManifestReports {
    private ScheduledCreditLineManifestReports() {}

    public static ScheduledCreditLineManifestReport buildScheduledCreditLineManifestReport(String title, List<ScheduledCreditLineManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledCreditLineManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledCreditLineManifestReport(title, totals, counts, clock.now());
    }
}
