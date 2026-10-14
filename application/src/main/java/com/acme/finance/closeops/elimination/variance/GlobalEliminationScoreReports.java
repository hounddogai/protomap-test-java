package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalEliminationScoreReports {
    private GlobalEliminationScoreReports() {}

    public static GlobalEliminationScoreReport buildGlobalEliminationScoreReport(String title, List<GlobalEliminationScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalEliminationScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalEliminationScoreReport(title, totals, counts, clock.now());
    }
}
