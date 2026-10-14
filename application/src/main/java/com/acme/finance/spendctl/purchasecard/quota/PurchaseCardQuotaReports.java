package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardQuotaReports {
    private PurchaseCardQuotaReports() {}

    public static PurchaseCardQuotaReport buildPurchaseCardQuotaReport(String title, List<PurchaseCardQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardQuotaReport(title, totals, counts, clock.now());
    }
}
