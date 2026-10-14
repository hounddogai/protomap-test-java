package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPoolEntryReports {
    private LegacyPoolEntryReports() {}

    public static LegacyPoolEntryReport buildLegacyPoolEntryReport(String title, List<LegacyPoolEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyPoolEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyPoolEntryReport(title, totals, counts, clock.now());
    }
}
