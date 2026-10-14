package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.cashmgmt.forecast.plan.ForecastAllocationPolicies;
import com.acme.finance.cashmgmt.forecast.plan.WeightedForecastCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalForecastMetricFromCheckpointBridge {
    private SeasonalForecastMetricFromCheckpointBridge() {}

    public static Map<String, Double> summarizeWeightedForecastCheckpointsForMetric(List<WeightedForecastCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedForecastCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalForecastMetric> deriveSeasonalForecastMetricsFromCheckpoint(List<WeightedForecastCheckpoint> items) {
        List<SeasonalForecastMetric> out = new ArrayList<>();
        for (WeightedForecastCheckpoint item : items) {
            SeasonalForecastMetric derived = SeasonalForecastMetrics.newSeasonalForecastMetric(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateSeasonalForecastMetric(SeasonalForecastMetric item) {
        return ForecastAllocationPolicies.classifyForecastAllocation(item.effectiveTotal());
    }
}
