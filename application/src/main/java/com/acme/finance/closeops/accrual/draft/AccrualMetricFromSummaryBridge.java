package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.closeops.accrual.summary.StrictAccrualSummary;
import com.acme.finance.closeops.accrual.summary.StrictAccrualSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualMetricFromSummaryBridge {
    private AccrualMetricFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictAccrualSummariesForMetric(List<StrictAccrualSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAccrualSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualMetric> deriveAccrualMetricsFromSummary(List<StrictAccrualSummary> items) {
        List<AccrualMetric> out = new ArrayList<>();
        for (StrictAccrualSummary item : items) {
            AccrualMetric derived = AccrualMetrics.newAccrualMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeAccrualMetric(AccrualMetric item) {
        return StrictAccrualSummaryPolicies.strictAccrualSummaryWeight(7, true);
    }
}
