package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.fpna.planversion.slot.LenientPlanVersionAdjustmentPolicies;
import com.acme.finance.fpna.planversion.slot.PlanVersionMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingScenarioCycleFromMappingBridge {
    private RollingScenarioCycleFromMappingBridge() {}

    public static Map<String, Double> summarizePlanVersionMappingsForCycle(List<PlanVersionMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingScenarioCycle> deriveRollingScenarioCyclesFromMapping(List<PlanVersionMapping> items) {
        List<RollingScenarioCycle> out = new ArrayList<>();
        for (PlanVersionMapping item : items) {
            RollingScenarioCycle derived = RollingScenarioCycles.newRollingScenarioCycle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleRollingScenarioCycle(RollingScenarioCycle item) {
        return LenientPlanVersionAdjustmentPolicies.lenientPlanVersionAdjustmentWeight(2, true);
    }
}
