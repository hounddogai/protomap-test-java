package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryVarianceThresholdReports {
    private PrimaryVarianceThresholdReports() {}

    public static PrimaryVarianceThresholdReport buildPrimaryVarianceThresholdReport(String title, List<PrimaryVarianceThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryVarianceThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryVarianceThresholdReport(title, totals, counts, clock.now());
    }
}
