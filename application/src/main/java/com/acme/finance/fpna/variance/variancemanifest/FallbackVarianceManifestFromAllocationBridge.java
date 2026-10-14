package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.fpna.scenario.allocation.ScenarioAllocation;
import com.acme.finance.fpna.scenario.allocation.ScenarioAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackVarianceManifestFromAllocationBridge {
    private FallbackVarianceManifestFromAllocationBridge() {}

    public static Map<String, Double> summarizeScenarioAllocationsForManifest(List<ScenarioAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackVarianceManifest> deriveFallbackVarianceManifestsFromAllocation(List<ScenarioAllocation> items) {
        List<FallbackVarianceManifest> out = new ArrayList<>();
        for (ScenarioAllocation item : items) {
            FallbackVarianceManifest derived = FallbackVarianceManifests.newFallbackVarianceManifest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planFallbackVarianceManifest(FallbackVarianceManifest item) {
        return ScenarioAllocationPolicies.scenarioAllocationBucket(item.weightedVolume());
    }
}
