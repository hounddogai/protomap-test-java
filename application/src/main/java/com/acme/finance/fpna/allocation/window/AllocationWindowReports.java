package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationWindowReports {
    private AllocationWindowReports() {}

    public static AllocationWindowReport buildAllocationWindowReport(String title, List<AllocationWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationWindowReport(title, totals, counts, clock.now());
    }
}
