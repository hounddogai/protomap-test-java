package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardPlanReports {
    private PurchaseCardPlanReports() {}

    public static PurchaseCardPlanReport buildPurchaseCardPlanReport(String title, List<PurchaseCardPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardPlanReport(title, totals, counts, clock.now());
    }
}
