package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalRatingWindowReports {
    private SeasonalRatingWindowReports() {}

    public static SeasonalRatingWindowReport buildSeasonalRatingWindowReport(String title, List<SeasonalRatingWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalRatingWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalRatingWindowReport(title, totals, counts, clock.now());
    }
}
