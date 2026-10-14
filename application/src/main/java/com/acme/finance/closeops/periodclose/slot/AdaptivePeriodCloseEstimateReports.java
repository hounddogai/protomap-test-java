package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptivePeriodCloseEstimateReports {
    private AdaptivePeriodCloseEstimateReports() {}

    public static AdaptivePeriodCloseEstimateReport buildAdaptivePeriodCloseEstimateReport(String title, List<AdaptivePeriodCloseEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptivePeriodCloseEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptivePeriodCloseEstimateReport(title, totals, counts, clock.now());
    }
}
