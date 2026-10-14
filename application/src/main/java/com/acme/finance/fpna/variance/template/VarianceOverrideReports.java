package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceOverrideReports {
    private VarianceOverrideReports() {}

    public static VarianceOverrideReport buildVarianceOverrideReport(String title, List<VarianceOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VarianceOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VarianceOverrideReport(title, totals, counts, clock.now());
    }
}
