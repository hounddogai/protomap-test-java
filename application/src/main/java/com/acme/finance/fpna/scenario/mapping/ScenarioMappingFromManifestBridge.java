package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.fpna.variance.variancemanifest.FallbackVarianceManifest;
import com.acme.finance.fpna.variance.variancemanifest.VarianceSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioMappingFromManifestBridge {
    private ScenarioMappingFromManifestBridge() {}

    public static Map<String, Double> summarizeFallbackVarianceManifestsForMapping(List<FallbackVarianceManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackVarianceManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioMapping> deriveScenarioMappingsFromManifest(List<FallbackVarianceManifest> items) {
        List<ScenarioMapping> out = new ArrayList<>();
        for (FallbackVarianceManifest item : items) {
            ScenarioMapping derived = ScenarioMappings.newScenarioMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectScenarioMapping(ScenarioMapping item) {
        return VarianceSchedulePolicies.varianceScheduleBucket(item.weightedLoad());
    }
}
