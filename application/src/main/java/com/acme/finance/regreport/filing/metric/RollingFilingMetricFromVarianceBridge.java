package com.acme.finance.regreport.filing.metric;

import com.acme.finance.regreport.filing.tier.StrictFilingRequestPolicies;
import com.acme.finance.regreport.filing.tier.StrictFilingVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingFilingMetricFromVarianceBridge {
    private RollingFilingMetricFromVarianceBridge() {}

    public static Map<String, Double> summarizeStrictFilingVariancesForMetric(List<StrictFilingVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictFilingVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingFilingMetric> deriveRollingFilingMetricsFromVariance(List<StrictFilingVariance> items) {
        List<RollingFilingMetric> out = new ArrayList<>();
        for (StrictFilingVariance item : items) {
            RollingFilingMetric derived = RollingFilingMetrics.newRollingFilingMetric(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeRollingFilingMetric(RollingFilingMetric item) {
        return StrictFilingRequestPolicies.classifyStrictFilingRequest(item.measuredValue());
    }
}
