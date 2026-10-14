package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationPolicyReports {
    private ReconciliationPolicyReports() {}

    public static ReconciliationPolicyReport buildReconciliationPolicyReport(String title, List<ReconciliationPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationPolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationPolicyReport(title, totals, counts, clock.now());
    }
}
