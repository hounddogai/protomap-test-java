package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualTierReports {
    private AccrualTierReports() {}

    public static AccrualTierReport buildAccrualTierReport(String title, List<AccrualTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualTierReport(title, totals, counts, clock.now());
    }
}
