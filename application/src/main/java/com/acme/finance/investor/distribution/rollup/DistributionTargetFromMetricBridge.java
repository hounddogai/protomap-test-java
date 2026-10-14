package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.investor.fund.metric.FundMetric;
import com.acme.finance.investor.fund.metric.FundMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionTargetFromMetricBridge {
    private DistributionTargetFromMetricBridge() {}

    public static Map<String, Double> summarizeFundMetricsForTarget(List<FundMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionTarget> deriveDistributionTargetsFromMetric(List<FundMetric> items) {
        List<DistributionTarget> out = new ArrayList<>();
        for (FundMetric item : items) {
            DistributionTarget derived = DistributionTargets.newDistributionTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileDistributionTarget(DistributionTarget item) {
        return FundMetricPolicies.fundMetricBucket(item.effectiveVolume());
    }
}
