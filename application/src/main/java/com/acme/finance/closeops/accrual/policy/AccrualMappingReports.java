package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualMappingReports {
    private AccrualMappingReports() {}

    public static AccrualMappingReport buildAccrualMappingReport(String title, List<AccrualMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualMappingReport(title, totals, counts, clock.now());
    }
}
