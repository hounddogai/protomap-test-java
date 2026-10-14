package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictLimitBreachEstimateReports {
    private StrictLimitBreachEstimateReports() {}

    public static StrictLimitBreachEstimateReport buildStrictLimitBreachEstimateReport(String title, List<StrictLimitBreachEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictLimitBreachEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictLimitBreachEstimateReport(title, totals, counts, clock.now());
    }
}
