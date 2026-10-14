package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedBillingQuotaReports {
    private WeightedBillingQuotaReports() {}

    public static WeightedBillingQuotaReport buildWeightedBillingQuotaReport(String title, List<WeightedBillingQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedBillingQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedBillingQuotaReport(title, totals, counts, clock.now());
    }
}
