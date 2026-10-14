package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanManifest;
import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioRollupFromManifestBridge {
    private ScenarioRollupFromManifestBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanManifestsForRollup(List<HeadcountPlanManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioRollup> deriveScenarioRollupsFromManifest(List<HeadcountPlanManifest> items) {
        List<ScenarioRollup> out = new ArrayList<>();
        for (HeadcountPlanManifest item : items) {
            ScenarioRollup derived = ScenarioRollups.newScenarioRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScenarioRollup(ScenarioRollup item) {
        return HeadcountPlanManifestPolicies.normalizeHeadcountPlanManifestCode(item.getCode());
    }
}
