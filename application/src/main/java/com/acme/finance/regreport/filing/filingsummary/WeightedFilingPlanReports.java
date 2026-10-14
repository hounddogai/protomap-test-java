package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedFilingPlanReports {
    private WeightedFilingPlanReports() {}

    public static WeightedFilingPlanReport buildWeightedFilingPlanReport(String title, List<WeightedFilingPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedFilingPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedFilingPlanReport(title, totals, counts, clock.now());
    }
}
