package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceSummaryReports {
    private StandalonePriceSummaryReports() {}

    public static StandalonePriceSummaryReport buildStandalonePriceSummaryReport(String title, List<StandalonePriceSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceSummaryReport(title, totals, counts, clock.now());
    }
}
