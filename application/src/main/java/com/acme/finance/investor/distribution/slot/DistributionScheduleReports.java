package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionScheduleReports {
    private DistributionScheduleReports() {}

    public static DistributionScheduleReport buildDistributionScheduleReport(String title, List<DistributionSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionSchedule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionScheduleReport(title, totals, counts, clock.now());
    }
}
