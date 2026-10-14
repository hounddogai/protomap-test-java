package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryStandalonePriceScoreReports {
    private PrimaryStandalonePriceScoreReports() {}

    public static PrimaryStandalonePriceScoreReport buildPrimaryStandalonePriceScoreReport(String title, List<PrimaryStandalonePriceScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryStandalonePriceScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryStandalonePriceScoreReport(title, totals, counts, clock.now());
    }
}
