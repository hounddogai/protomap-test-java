package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingHeadcountPlanMetricReports {
    private PendingHeadcountPlanMetricReports() {}

    public static PendingHeadcountPlanMetricReport buildPendingHeadcountPlanMetricReport(String title, List<PendingHeadcountPlanMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingHeadcountPlanMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingHeadcountPlanMetricReport(title, totals, counts, clock.now());
    }
}
