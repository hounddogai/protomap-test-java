package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReconciliationCycleReports {
    private FallbackReconciliationCycleReports() {}

    public static FallbackReconciliationCycleReport buildFallbackReconciliationCycleReport(String title, List<FallbackReconciliationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackReconciliationCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackReconciliationCycleReport(title, totals, counts, clock.now());
    }
}
