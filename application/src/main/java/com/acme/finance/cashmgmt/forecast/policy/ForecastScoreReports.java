package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastScoreReports {
    private ForecastScoreReports() {}

    public static ForecastScoreReport buildForecastScoreReport(String title, List<ForecastScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ForecastScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ForecastScoreReport(title, totals, counts, clock.now());
    }
}
