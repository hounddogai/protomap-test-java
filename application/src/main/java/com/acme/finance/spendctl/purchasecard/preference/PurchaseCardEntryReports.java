package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardEntryReports {
    private PurchaseCardEntryReports() {}

    public static PurchaseCardEntryReport buildPurchaseCardEntryReport(String title, List<PurchaseCardEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardEntryReport(title, totals, counts, clock.now());
    }
}
