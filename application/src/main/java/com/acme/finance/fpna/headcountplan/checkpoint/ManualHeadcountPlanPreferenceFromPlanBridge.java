package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.fpna.scenario.recorditem.CappedScenarioNoticePolicies;
import com.acme.finance.fpna.scenario.recorditem.ScenarioPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualHeadcountPlanPreferenceFromPlanBridge {
    private ManualHeadcountPlanPreferenceFromPlanBridge() {}

    public static Map<String, Double> summarizeScenarioPlansForPreference(List<ScenarioPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualHeadcountPlanPreference> deriveManualHeadcountPlanPreferencesFromPlan(List<ScenarioPlan> items) {
        List<ManualHeadcountPlanPreference> out = new ArrayList<>();
        for (ScenarioPlan item : items) {
            ManualHeadcountPlanPreference derived = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveManualHeadcountPlanPreference(ManualHeadcountPlanPreference item) {
        return CappedScenarioNoticePolicies.cappedScenarioNoticeBucket(item.measuredValue());
    }
}
