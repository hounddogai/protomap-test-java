package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingCycleReports {
    private RatingCycleReports() {}

    public static RatingCycleReport buildRatingCycleReport(String title, List<RatingCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingCycleReport(title, totals, counts, clock.now());
    }
}
