package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledSpendLimitMetricReports {
    private ScheduledSpendLimitMetricReports() {}

    public static ScheduledSpendLimitMetricReport buildScheduledSpendLimitMetricReport(String title, List<ScheduledSpendLimitMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledSpendLimitMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledSpendLimitMetricReport(title, totals, counts, clock.now());
    }
}
