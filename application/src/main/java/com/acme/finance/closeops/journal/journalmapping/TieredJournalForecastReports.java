package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredJournalForecastReports {
    private TieredJournalForecastReports() {}

    public static TieredJournalForecastReport buildTieredJournalForecastReport(String title, List<TieredJournalForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredJournalForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredJournalForecastReport(title, totals, counts, clock.now());
    }
}
