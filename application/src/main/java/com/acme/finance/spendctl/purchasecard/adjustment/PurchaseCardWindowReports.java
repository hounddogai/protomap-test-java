package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardWindowReports {
    private PurchaseCardWindowReports() {}

    public static PurchaseCardWindowReport buildPurchaseCardWindowReport(String title, List<PurchaseCardWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardWindowReport(title, totals, counts, clock.now());
    }
}
