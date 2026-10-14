package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyEliminationTierReports {
    private LegacyEliminationTierReports() {}

    public static LegacyEliminationTierReport buildLegacyEliminationTierReport(String title, List<LegacyEliminationTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyEliminationTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyEliminationTierReport(title, totals, counts, clock.now());
    }
}
