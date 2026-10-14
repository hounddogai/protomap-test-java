package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceReviewReports {
    private StandalonePriceReviewReports() {}

    public static StandalonePriceReviewReport buildStandalonePriceReviewReport(String title, List<StandalonePriceReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceReviewReport(title, totals, counts, clock.now());
    }
}
