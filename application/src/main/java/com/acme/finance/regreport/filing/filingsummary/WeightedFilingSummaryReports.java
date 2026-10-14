package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedFilingSummaryReports {
    private WeightedFilingSummaryReports() {}

    public static WeightedFilingSummaryReport buildWeightedFilingSummaryReport(String title, List<WeightedFilingSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedFilingSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedFilingSummaryReport(title, totals, counts, clock.now());
    }
}
