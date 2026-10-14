package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingRuleReports {
    private RatingRuleReports() {}

    public static RatingRuleReport buildRatingRuleReport(String title, List<RatingRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingRuleReport(title, totals, counts, clock.now());
    }
}
