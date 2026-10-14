package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSweepReviewReports {
    private TieredSweepReviewReports() {}

    public static TieredSweepReviewReport buildTieredSweepReviewReport(String title, List<TieredSweepReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredSweepReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredSweepReviewReport(title, totals, counts, clock.now());
    }
}
