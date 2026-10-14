package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingTemplateReports {
    private RatingTemplateReports() {}

    public static RatingTemplateReport buildRatingTemplateReport(String title, List<RatingTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingTemplateReport(title, totals, counts, clock.now());
    }
}
