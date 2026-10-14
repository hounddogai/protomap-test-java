package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPolicyBreachReviewReports {
    private SeasonalPolicyBreachReviewReports() {}

    public static SeasonalPolicyBreachReviewReport buildSeasonalPolicyBreachReviewReport(String title, List<SeasonalPolicyBreachReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalPolicyBreachReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalPolicyBreachReviewReport(title, totals, counts, clock.now());
    }
}
