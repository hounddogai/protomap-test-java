package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardDigestReports {
    private PurchaseCardDigestReports() {}

    public static PurchaseCardDigestReport buildPurchaseCardDigestReport(String title, List<PurchaseCardDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardDigestReport(title, totals, counts, clock.now());
    }
}
