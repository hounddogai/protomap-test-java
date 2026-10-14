package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRenewalAssignmentReports {
    private ScheduledRenewalAssignmentReports() {}

    public static ScheduledRenewalAssignmentReport buildScheduledRenewalAssignmentReport(String title, List<ScheduledRenewalAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledRenewalAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledRenewalAssignmentReport(title, totals, counts, clock.now());
    }
}
