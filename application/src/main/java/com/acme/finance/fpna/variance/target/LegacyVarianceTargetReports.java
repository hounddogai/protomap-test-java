package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyVarianceTargetReports {
    private LegacyVarianceTargetReports() {}

    public static LegacyVarianceTargetReport buildLegacyVarianceTargetReport(String title, List<LegacyVarianceTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyVarianceTarget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyVarianceTargetReport(title, totals, counts, clock.now());
    }
}
