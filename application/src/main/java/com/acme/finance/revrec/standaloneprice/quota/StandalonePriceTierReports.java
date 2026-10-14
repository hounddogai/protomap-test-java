package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceTierReports {
    private StandalonePriceTierReports() {}

    public static StandalonePriceTierReport buildStandalonePriceTierReport(String title, List<StandalonePriceTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceTierReport(title, totals, counts, clock.now());
    }
}
