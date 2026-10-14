package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualMilestoneReports {
    private AccrualMilestoneReports() {}

    public static AccrualMilestoneReport buildAccrualMilestoneReport(String title, List<AccrualMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualMilestoneReport(title, totals, counts, clock.now());
    }
}
