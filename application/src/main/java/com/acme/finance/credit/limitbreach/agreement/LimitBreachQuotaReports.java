package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachQuotaReports {
    private LimitBreachQuotaReports() {}

    public static LimitBreachQuotaReport buildLimitBreachQuotaReport(String title, List<LimitBreachQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachQuota item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachQuotaReport(title, totals, counts, clock.now());
    }
}
