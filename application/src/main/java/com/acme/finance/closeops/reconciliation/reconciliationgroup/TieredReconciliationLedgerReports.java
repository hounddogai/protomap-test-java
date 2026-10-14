package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredReconciliationLedgerReports {
    private TieredReconciliationLedgerReports() {}

    public static TieredReconciliationLedgerReport buildTieredReconciliationLedgerReport(String title, List<TieredReconciliationLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredReconciliationLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredReconciliationLedgerReport(title, totals, counts, clock.now());
    }
}
