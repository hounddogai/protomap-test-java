package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingRuleReports {
    private AdaptiveRatingRuleReports() {}

    public static AdaptiveRatingRuleReport buildAdaptiveRatingRuleReport(String title, List<AdaptiveRatingRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveRatingRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveRatingRuleReport(title, totals, counts, clock.now());
    }
}
