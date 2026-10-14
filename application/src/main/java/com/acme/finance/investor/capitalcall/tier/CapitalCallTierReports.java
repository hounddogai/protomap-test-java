package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallTierReports {
    private CapitalCallTierReports() {}

    public static CapitalCallTierReport buildCapitalCallTierReport(String title, List<CapitalCallTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CapitalCallTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CapitalCallTierReport(title, totals, counts, clock.now());
    }
}
