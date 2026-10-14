package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.fpna.planversion.versionthreshold.PlanVersionSchedulePolicies;
import com.acme.finance.fpna.planversion.versionthreshold.TieredPlanVersionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioAssignmentFromThresholdBridge {
    private ScenarioAssignmentFromThresholdBridge() {}

    public static Map<String, Double> summarizeTieredPlanVersionThresholdsForAssignment(List<TieredPlanVersionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPlanVersionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioAssignment> deriveScenarioAssignmentsFromThreshold(List<TieredPlanVersionThreshold> items) {
        List<ScenarioAssignment> out = new ArrayList<>();
        for (TieredPlanVersionThreshold item : items) {
            ScenarioAssignment derived = ScenarioAssignments.newScenarioAssignment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeScenarioAssignment(ScenarioAssignment item) {
        return PlanVersionSchedulePolicies.planVersionScheduleWeight(5, true);
    }
}
