package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardTierReports {
    private PurchaseCardTierReports() {}

    public static PurchaseCardTierReport buildPurchaseCardTierReport(String title, List<PurchaseCardTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardTierReport(title, totals, counts, clock.now());
    }
}
