package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardNoticeReports {
    private PurchaseCardNoticeReports() {}

    public static PurchaseCardNoticeReport buildPurchaseCardNoticeReport(String title, List<PurchaseCardNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardNoticeReport(title, totals, counts, clock.now());
    }
}
