package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationExceptionReports {
    private AllocationExceptionReports() {}

    public static AllocationExceptionReport buildAllocationExceptionReport(String title, List<AllocationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationExceptionReport(title, totals, counts, clock.now());
    }
}
