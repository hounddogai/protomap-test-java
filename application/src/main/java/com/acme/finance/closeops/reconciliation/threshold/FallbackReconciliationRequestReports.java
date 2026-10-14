package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReconciliationRequestReports {
    private FallbackReconciliationRequestReports() {}

    public static FallbackReconciliationRequestReport buildFallbackReconciliationRequestReport(String title, List<FallbackReconciliationRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackReconciliationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackReconciliationRequestReport(title, totals, counts, clock.now());
    }
}
