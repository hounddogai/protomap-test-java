package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationEntryReports {
    private ConsolidationEntryReports() {}

    public static ConsolidationEntryReport buildConsolidationEntryReport(String title, List<ConsolidationEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationEntryReport(title, totals, counts, clock.now());
    }
}
