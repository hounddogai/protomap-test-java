package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualReconciliationBaselineReports {
    private ManualReconciliationBaselineReports() {}

    public static ManualReconciliationBaselineReport buildManualReconciliationBaselineReport(String title, List<ManualReconciliationBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualReconciliationBaseline item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualReconciliationBaselineReport(title, totals, counts, clock.now());
    }
}
