package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseSlotReports {
    private LeaseSlotReports() {}

    public static LeaseSlotReport buildLeaseSlotReport(String title, List<LeaseSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseSlotReport(title, totals, counts, clock.now());
    }
}
