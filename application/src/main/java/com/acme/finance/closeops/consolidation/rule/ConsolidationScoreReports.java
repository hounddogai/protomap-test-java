package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationScoreReports {
    private ConsolidationScoreReports() {}

    public static ConsolidationScoreReport buildConsolidationScoreReport(String title, List<ConsolidationScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationScoreReport(title, totals, counts, clock.now());
    }
}
