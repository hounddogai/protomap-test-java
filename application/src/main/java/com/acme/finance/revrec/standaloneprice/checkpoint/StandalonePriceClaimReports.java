package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceClaimReports {
    private StandalonePriceClaimReports() {}

    public static StandalonePriceClaimReport buildStandalonePriceClaimReport(String title, List<StandalonePriceClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceClaimReport(title, totals, counts, clock.now());
    }
}
