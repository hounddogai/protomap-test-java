package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientReconciliationRuleReports {
    private LenientReconciliationRuleReports() {}

    public static LenientReconciliationRuleReport buildLenientReconciliationRuleReport(String title, List<LenientReconciliationRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientReconciliationRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientReconciliationRuleReport(title, totals, counts, clock.now());
    }
}
