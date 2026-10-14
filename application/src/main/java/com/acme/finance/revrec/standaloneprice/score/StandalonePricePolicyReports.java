package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePricePolicyReports {
    private StandalonePricePolicyReports() {}

    public static StandalonePricePolicyReport buildStandalonePricePolicyReport(String title, List<StandalonePricePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePricePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePricePolicyReport(title, totals, counts, clock.now());
    }
}
