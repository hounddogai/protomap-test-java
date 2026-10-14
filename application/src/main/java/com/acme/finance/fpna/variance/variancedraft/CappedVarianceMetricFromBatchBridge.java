package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.fpna.scenario.scenariobundle.RegionalScenarioBatch;
import com.acme.finance.fpna.scenario.scenariobundle.RegionalScenarioBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedVarianceMetricFromBatchBridge {
    private CappedVarianceMetricFromBatchBridge() {}

    public static Map<String, Double> summarizeRegionalScenarioBatchesForMetric(List<RegionalScenarioBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalScenarioBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedVarianceMetric> deriveCappedVarianceMetricsFromBatch(List<RegionalScenarioBatch> items) {
        List<CappedVarianceMetric> out = new ArrayList<>();
        for (RegionalScenarioBatch item : items) {
            CappedVarianceMetric derived = CappedVarianceMetrics.newCappedVarianceMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCappedVarianceMetric(CappedVarianceMetric item) {
        return RegionalScenarioBatchPolicies.regionalScenarioBatchBucket(item.effectiveTotal());
    }
}
