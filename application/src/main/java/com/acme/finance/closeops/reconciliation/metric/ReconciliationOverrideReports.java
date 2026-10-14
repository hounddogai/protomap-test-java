package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationOverrideReports {
    private ReconciliationOverrideReports() {}

    public static ReconciliationOverrideReport buildReconciliationOverrideReport(String title, List<ReconciliationOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationOverrideReport(title, totals, counts, clock.now());
    }
}
