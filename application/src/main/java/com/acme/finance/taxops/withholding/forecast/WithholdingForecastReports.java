package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingForecastReports {
    private WithholdingForecastReports() {}

    public static WithholdingForecastReport buildWithholdingForecastReport(String title, List<WithholdingForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingForecastReport(title, totals, counts, clock.now());
    }
}
