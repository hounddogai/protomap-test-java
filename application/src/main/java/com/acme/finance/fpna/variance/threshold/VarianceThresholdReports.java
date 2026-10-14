package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceThresholdReports {
    private VarianceThresholdReports() {}

    public static VarianceThresholdReport buildVarianceThresholdReport(String title, List<VarianceThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VarianceThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VarianceThresholdReport(title, totals, counts, clock.now());
    }
}
