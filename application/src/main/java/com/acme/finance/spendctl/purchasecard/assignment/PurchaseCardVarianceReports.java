package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardVarianceReports {
    private PurchaseCardVarianceReports() {}

    public static PurchaseCardVarianceReport buildPurchaseCardVarianceReport(String title, List<PurchaseCardVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardVarianceReport(title, totals, counts, clock.now());
    }
}
