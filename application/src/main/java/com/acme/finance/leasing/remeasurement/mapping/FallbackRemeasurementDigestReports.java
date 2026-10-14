package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRemeasurementDigestReports {
    private FallbackRemeasurementDigestReports() {}

    public static FallbackRemeasurementDigestReport buildFallbackRemeasurementDigestReport(String title, List<FallbackRemeasurementDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackRemeasurementDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackRemeasurementDigestReport(title, totals, counts, clock.now());
    }
}
