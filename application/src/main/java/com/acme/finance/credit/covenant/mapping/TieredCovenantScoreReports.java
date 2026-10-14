package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCovenantScoreReports {
    private TieredCovenantScoreReports() {}

    public static TieredCovenantScoreReport buildTieredCovenantScoreReport(String title, List<TieredCovenantScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredCovenantScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredCovenantScoreReport(title, totals, counts, clock.now());
    }
}
