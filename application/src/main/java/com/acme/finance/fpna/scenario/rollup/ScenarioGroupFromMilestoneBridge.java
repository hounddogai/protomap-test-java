package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.fpna.variance.request.VarianceMilestone;
import com.acme.finance.fpna.variance.request.VarianceRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioGroupFromMilestoneBridge {
    private ScenarioGroupFromMilestoneBridge() {}

    public static Map<String, Double> summarizeVarianceMilestonesForGroup(List<VarianceMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioGroup> deriveScenarioGroupsFromMilestone(List<VarianceMilestone> items) {
        List<ScenarioGroup> out = new ArrayList<>();
        for (VarianceMilestone item : items) {
            ScenarioGroup derived = ScenarioGroups.newScenarioGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveScenarioGroup(ScenarioGroup item) {
        return VarianceRequestPolicies.normalizeVarianceRequestCode(item.getCode());
    }
}
