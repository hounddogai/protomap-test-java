package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPlanVersionThresholdReports {
    private TieredPlanVersionThresholdReports() {}

    public static TieredPlanVersionThresholdReport buildTieredPlanVersionThresholdReport(String title, List<TieredPlanVersionThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredPlanVersionThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredPlanVersionThresholdReport(title, totals, counts, clock.now());
    }
}
