package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredFilingEntryReports {
    private TieredFilingEntryReports() {}

    public static TieredFilingEntryReport buildTieredFilingEntryReport(String title, List<TieredFilingEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredFilingEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredFilingEntryReport(title, totals, counts, clock.now());
    }
}
