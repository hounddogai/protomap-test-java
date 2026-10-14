package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionForecastReports {
    private CashPositionForecastReports() {}

    public static CashPositionForecastReport buildCashPositionForecastReport(String title, List<CashPositionForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionForecastReport(title, totals, counts, clock.now());
    }
}
