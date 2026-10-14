package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationForecastReports {
    private AllocationForecastReports() {}

    public static AllocationForecastReport buildAllocationForecastReport(String title, List<AllocationForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationForecastReport(title, totals, counts, clock.now());
    }
}
