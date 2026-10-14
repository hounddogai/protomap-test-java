package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.investor.distribution.allocation.DefaultDistributionOverridePolicies;
import com.acme.finance.investor.distribution.allocation.RollingDistributionVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallMetricFromVarianceBridge {
    private CapitalCallMetricFromVarianceBridge() {}

    public static Map<String, Double> summarizeRollingDistributionVariancesForMetric(List<RollingDistributionVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingDistributionVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallMetric> deriveCapitalCallMetricsFromVariance(List<RollingDistributionVariance> items) {
        List<CapitalCallMetric> out = new ArrayList<>();
        for (RollingDistributionVariance item : items) {
            CapitalCallMetric derived = CapitalCallMetrics.newCapitalCallMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveCapitalCallMetric(CapitalCallMetric item) {
        return DefaultDistributionOverridePolicies.defaultDistributionOverrideWeight(1, true);
    }
}
