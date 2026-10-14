package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceDraftReports {
    private StandalonePriceDraftReports() {}

    public static StandalonePriceDraftReport buildStandalonePriceDraftReport(String title, List<StandalonePriceDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceDraftReport(title, totals, counts, clock.now());
    }
}
