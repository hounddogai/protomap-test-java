package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFilingEntryReports {
    private RollingFilingEntryReports() {}

    public static RollingFilingEntryReport buildRollingFilingEntryReport(String title, List<RollingFilingEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingFilingEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingFilingEntryReport(title, totals, counts, clock.now());
    }
}
