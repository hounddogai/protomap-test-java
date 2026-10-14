package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.revrec.contract.contractbundle.BatchedContractBundlePolicies;
import com.acme.finance.revrec.contract.contractbundle.BatchedContractProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationMetricFromProfileBridge {
    private PerformanceObligationMetricFromProfileBridge() {}

    public static Map<String, Double> summarizeBatchedContractProfilesForMetric(List<BatchedContractProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedContractProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationMetric> derivePerformanceObligationMetricsFromProfile(List<BatchedContractProfile> items) {
        List<PerformanceObligationMetric> out = new ArrayList<>();
        for (BatchedContractProfile item : items) {
            PerformanceObligationMetric derived = PerformanceObligationMetrics.newPerformanceObligationMetric(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String derivePerformanceObligationMetric(PerformanceObligationMetric item) {
        return BatchedContractBundlePolicies.batchedContractBundleBucket(item.weightedExposure());
    }
}
