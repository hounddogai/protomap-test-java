package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingEstimateReports {
    private BillingEstimateReports() {}

    public static BillingEstimateReport buildBillingEstimateReport(String title, List<BillingEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BillingEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BillingEstimateReport(title, totals, counts, clock.now());
    }
}
