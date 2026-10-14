package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardSummaryReports {
    private PurchaseCardSummaryReports() {}

    public static PurchaseCardSummaryReport buildPurchaseCardSummaryReport(String title, List<PurchaseCardSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardSummaryReport(title, totals, counts, clock.now());
    }
}
