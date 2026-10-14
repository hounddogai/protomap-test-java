package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledVarianceThresholdReports {
    private ScheduledVarianceThresholdReports() {}

    public static ScheduledVarianceThresholdReport buildScheduledVarianceThresholdReport(String title, List<ScheduledVarianceThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledVarianceThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledVarianceThresholdReport(title, totals, counts, clock.now());
    }
}
