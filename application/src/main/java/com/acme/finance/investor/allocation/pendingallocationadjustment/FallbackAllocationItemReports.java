package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackAllocationItemReports {
    private FallbackAllocationItemReports() {}

    public static FallbackAllocationItemReport buildFallbackAllocationItemReport(String title, List<FallbackAllocationItem> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackAllocationItem item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackAllocationItemReport(title, totals, counts, clock.now());
    }
}
