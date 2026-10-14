package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceBundleReports {
    private VarianceBundleReports() {}

    public static VarianceBundleReport buildVarianceBundleReport(String title, List<VarianceBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VarianceBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VarianceBundleReport(title, totals, counts, clock.now());
    }
}
