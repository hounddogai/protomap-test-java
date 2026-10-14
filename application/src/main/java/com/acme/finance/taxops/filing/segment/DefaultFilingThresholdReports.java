package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultFilingThresholdReports {
    private DefaultFilingThresholdReports() {}

    public static DefaultFilingThresholdReport buildDefaultFilingThresholdReport(String title, List<DefaultFilingThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultFilingThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultFilingThresholdReport(title, totals, counts, clock.now());
    }
}
