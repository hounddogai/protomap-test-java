package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationSummaryReports {
    private ReconciliationSummaryReports() {}

    public static ReconciliationSummaryReport buildReconciliationSummaryReport(String title, List<ReconciliationSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationSummaryReport(title, totals, counts, clock.now());
    }
}
