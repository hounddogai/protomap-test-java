package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalLeasePlanReports {
    private RegionalLeasePlanReports() {}

    public static RegionalLeasePlanReport buildRegionalLeasePlanReport(String title, List<RegionalLeasePlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalLeasePlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalLeasePlanReport(title, totals, counts, clock.now());
    }
}
