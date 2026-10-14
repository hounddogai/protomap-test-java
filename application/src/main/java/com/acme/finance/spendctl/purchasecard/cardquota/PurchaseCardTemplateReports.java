package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardTemplateReports {
    private PurchaseCardTemplateReports() {}

    public static PurchaseCardTemplateReport buildPurchaseCardTemplateReport(String title, List<PurchaseCardTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardTemplateReport(title, totals, counts, clock.now());
    }
}
