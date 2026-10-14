package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationDigestReports {
    private ReconciliationDigestReports() {}

    public static ReconciliationDigestReport buildReconciliationDigestReport(String title, List<ReconciliationDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationDigestReport(title, totals, counts, clock.now());
    }
}
