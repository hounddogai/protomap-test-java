package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationSlotReports {
    private AllocationSlotReports() {}

    public static AllocationSlotReport buildAllocationSlotReport(String title, List<AllocationSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationSlotReport(title, totals, counts, clock.now());
    }
}
