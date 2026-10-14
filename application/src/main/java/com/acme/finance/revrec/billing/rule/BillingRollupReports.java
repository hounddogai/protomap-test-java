package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingRollupReports {
    private BillingRollupReports() {}

    public static BillingRollupReport buildBillingRollupReport(String title, List<BillingRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BillingRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BillingRollupReport(title, totals, counts, clock.now());
    }
}
