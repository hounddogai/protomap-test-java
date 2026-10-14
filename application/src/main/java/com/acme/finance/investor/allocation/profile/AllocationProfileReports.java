package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationProfileReports {
    private AllocationProfileReports() {}

    public static AllocationProfileReport buildAllocationProfileReport(String title, List<AllocationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationProfileReport(title, totals, counts, clock.now());
    }
}
