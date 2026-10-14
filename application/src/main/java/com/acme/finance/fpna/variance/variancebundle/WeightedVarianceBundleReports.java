package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedVarianceBundleReports {
    private WeightedVarianceBundleReports() {}

    public static WeightedVarianceBundleReport buildWeightedVarianceBundleReport(String title, List<WeightedVarianceBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedVarianceBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedVarianceBundleReport(title, totals, counts, clock.now());
    }
}
