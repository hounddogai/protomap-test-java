package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseEntryReports {
    private LeaseEntryReports() {}

    public static LeaseEntryReport buildLeaseEntryReport(String title, List<LeaseEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseEntryReport(title, totals, counts, clock.now());
    }
}
