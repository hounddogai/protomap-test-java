package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalDriverVarianceReports {
    private SeasonalDriverVarianceReports() {}

    public static SeasonalDriverVarianceReport buildSeasonalDriverVarianceReport(String title, List<SeasonalDriverVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalDriverVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalDriverVarianceReport(title, totals, counts, clock.now());
    }
}
