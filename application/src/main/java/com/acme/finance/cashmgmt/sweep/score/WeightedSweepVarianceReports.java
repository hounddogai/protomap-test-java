package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedSweepVarianceReports {
    private WeightedSweepVarianceReports() {}

    public static WeightedSweepVarianceReport buildWeightedSweepVarianceReport(String title, List<WeightedSweepVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedSweepVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedSweepVarianceReport(title, totals, counts, clock.now());
    }
}
