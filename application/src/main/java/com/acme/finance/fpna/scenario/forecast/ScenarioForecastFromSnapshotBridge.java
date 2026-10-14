package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.fpna.allocation.window.BatchedAllocationGroupPolicies;
import com.acme.finance.fpna.allocation.window.BatchedAllocationSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioForecastFromSnapshotBridge {
    private ScenarioForecastFromSnapshotBridge() {}

    public static Map<String, Double> summarizeBatchedAllocationSnapshotsForForecast(List<BatchedAllocationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedAllocationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioForecast> deriveScenarioForecastsFromSnapshot(List<BatchedAllocationSnapshot> items) {
        List<ScenarioForecast> out = new ArrayList<>();
        for (BatchedAllocationSnapshot item : items) {
            ScenarioForecast derived = ScenarioForecasts.newScenarioForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScenarioForecast(ScenarioForecast item) {
        return BatchedAllocationGroupPolicies.batchedAllocationGroupBucket(item.weightedTotal());
    }
}
