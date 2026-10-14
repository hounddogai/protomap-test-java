package com.acme.finance.fpna.driver.metric;

import com.acme.finance.fpna.scenario.variance.BatchedScenarioOverride;
import com.acme.finance.fpna.scenario.variance.SeasonalScenarioSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverMetricFromOverrideBridge {
    private DriverMetricFromOverrideBridge() {}

    public static Map<String, Double> summarizeBatchedScenarioOverridesForMetric(List<BatchedScenarioOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedScenarioOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DriverMetric> deriveDriverMetricsFromOverride(List<BatchedScenarioOverride> items) {
        List<DriverMetric> out = new ArrayList<>();
        for (BatchedScenarioOverride item : items) {
            DriverMetric derived = DriverMetrics.newDriverMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeDriverMetric(DriverMetric item) {
        return SeasonalScenarioSnapshotPolicies.seasonalScenarioSnapshotWeight(6, true);
    }
}
