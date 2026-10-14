package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPoolAssignmentReports {
    private ManualPoolAssignmentReports() {}

    public static ManualPoolAssignmentReport buildManualPoolAssignmentReport(String title, List<ManualPoolAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualPoolAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualPoolAssignmentReport(title, totals, counts, clock.now());
    }
}
