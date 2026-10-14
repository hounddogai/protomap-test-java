package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalQuotaReports {
    private RenewalQuotaReports() {}

    public static RenewalQuotaReport buildRenewalQuotaReport(String title, List<RenewalQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RenewalQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RenewalQuotaReport(title, totals, counts, clock.now());
    }
}
