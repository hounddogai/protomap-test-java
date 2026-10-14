package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAllocationRuleReports {
    private StrictAllocationRuleReports() {}

    public static StrictAllocationRuleReport buildStrictAllocationRuleReport(String title, List<StrictAllocationRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictAllocationRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictAllocationRuleReport(title, totals, counts, clock.now());
    }
}
