package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPurchaseCardBundleReports {
    private ScheduledPurchaseCardBundleReports() {}

    public static ScheduledPurchaseCardBundleReport buildScheduledPurchaseCardBundleReport(String title, List<ScheduledPurchaseCardBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledPurchaseCardBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledPurchaseCardBundleReport(title, totals, counts, clock.now());
    }
}
