package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalPurchaseCardQuotaReports {
    private GlobalPurchaseCardQuotaReports() {}

    public static GlobalPurchaseCardQuotaReport buildGlobalPurchaseCardQuotaReport(String title, List<GlobalPurchaseCardQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalPurchaseCardQuota item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalPurchaseCardQuotaReport(title, totals, counts, clock.now());
    }
}
