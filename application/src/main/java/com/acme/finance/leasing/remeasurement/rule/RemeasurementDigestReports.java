package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementDigestReports {
    private RemeasurementDigestReports() {}

    public static RemeasurementDigestReport buildRemeasurementDigestReport(String title, List<RemeasurementDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementDigestReport(title, totals, counts, clock.now());
    }
}
