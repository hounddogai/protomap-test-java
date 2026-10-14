package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualBaselineReports {
    private AccrualBaselineReports() {}

    public static AccrualBaselineReport buildAccrualBaselineReport(String title, List<AccrualBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualBaselineReport(title, totals, counts, clock.now());
    }
}
