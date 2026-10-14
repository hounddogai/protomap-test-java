package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceTargetReports {
    private VarianceTargetReports() {}

    public static VarianceTargetReport buildVarianceTargetReport(String title, List<VarianceTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VarianceTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VarianceTargetReport(title, totals, counts, clock.now());
    }
}
