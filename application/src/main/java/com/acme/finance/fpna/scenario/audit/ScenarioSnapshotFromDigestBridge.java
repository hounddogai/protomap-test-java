package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.fpna.scenario.template.ScenarioDigest;
import com.acme.finance.fpna.scenario.template.ScenarioTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioSnapshotFromDigestBridge {
    private ScenarioSnapshotFromDigestBridge() {}

    public static Map<String, Double> summarizeScenarioDigestsForSnapshot(List<ScenarioDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioSnapshot> deriveScenarioSnapshotsFromDigest(List<ScenarioDigest> items) {
        List<ScenarioSnapshot> out = new ArrayList<>();
        for (ScenarioDigest item : items) {
            ScenarioSnapshot derived = ScenarioSnapshots.newScenarioSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveScenarioSnapshot(ScenarioSnapshot item) {
        return ScenarioTemplatePolicies.scenarioTemplateWeight(6, true);
    }
}
