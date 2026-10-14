package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationProfileReports {
    private ReconciliationProfileReports() {}

    public static ReconciliationProfileReport buildReconciliationProfileReport(String title, List<ReconciliationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationProfileReport(title, totals, counts, clock.now());
    }
}
