package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationExceptionReports {
    private ReconciliationExceptionReports() {}

    public static ReconciliationExceptionReport buildReconciliationExceptionReport(String title, List<ReconciliationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationExceptionReport(title, totals, counts, clock.now());
    }
}
