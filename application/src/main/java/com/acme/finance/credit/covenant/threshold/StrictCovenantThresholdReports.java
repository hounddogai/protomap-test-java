package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCovenantThresholdReports {
    private StrictCovenantThresholdReports() {}

    public static StrictCovenantThresholdReport buildStrictCovenantThresholdReport(String title, List<StrictCovenantThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictCovenantThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictCovenantThresholdReport(title, totals, counts, clock.now());
    }
}
