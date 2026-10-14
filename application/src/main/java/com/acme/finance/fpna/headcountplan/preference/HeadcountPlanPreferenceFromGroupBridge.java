package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.fpna.scenario.rollup.ScenarioAssignmentPolicies;
import com.acme.finance.fpna.scenario.rollup.ScenarioGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanPreferenceFromGroupBridge {
    private HeadcountPlanPreferenceFromGroupBridge() {}

    public static Map<String, Double> summarizeScenarioGroupsForPreference(List<ScenarioGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanPreference> deriveHeadcountPlanPreferencesFromGroup(List<ScenarioGroup> items) {
        List<HeadcountPlanPreference> out = new ArrayList<>();
        for (ScenarioGroup item : items) {
            HeadcountPlanPreference derived = HeadcountPlanPreferences.newHeadcountPlanPreference(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignHeadcountPlanPreference(HeadcountPlanPreference item) {
        return ScenarioAssignmentPolicies.scenarioAssignmentWeight(4, true);
    }
}
