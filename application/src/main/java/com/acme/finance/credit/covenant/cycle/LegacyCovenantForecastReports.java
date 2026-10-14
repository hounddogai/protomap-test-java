package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCovenantForecastReports {
    private LegacyCovenantForecastReports() {}

    public static LegacyCovenantForecastReport buildLegacyCovenantForecastReport(String title, List<LegacyCovenantForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyCovenantForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyCovenantForecastReport(title, totals, counts, clock.now());
    }
}
