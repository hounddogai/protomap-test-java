package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPlanVersionVarianceReports {
    private FallbackPlanVersionVarianceReports() {}

    public static FallbackPlanVersionVarianceReport buildFallbackPlanVersionVarianceReport(String title, List<FallbackPlanVersionVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackPlanVersionVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackPlanVersionVarianceReport(title, totals, counts, clock.now());
    }
}
