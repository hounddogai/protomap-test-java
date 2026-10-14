package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationEntryReports {
    private ReconciliationEntryReports() {}

    public static ReconciliationEntryReport buildReconciliationEntryReport(String title, List<ReconciliationEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationEntryReport(title, totals, counts, clock.now());
    }
}
