package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalNavThresholdReports {
    private GlobalNavThresholdReports() {}

    public static GlobalNavThresholdReport buildGlobalNavThresholdReport(String title, List<GlobalNavThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalNavThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalNavThresholdReport(title, totals, counts, clock.now());
    }
}
