package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.fpna.planversion.bundle.PlanVersionBundle;
import com.acme.finance.fpna.planversion.bundle.PlanVersionVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioTargetFromBundleBridge {
    private ScenarioTargetFromBundleBridge() {}

    public static Map<String, Double> summarizePlanVersionBundlesForTarget(List<PlanVersionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioTarget> deriveScenarioTargetsFromBundle(List<PlanVersionBundle> items) {
        List<ScenarioTarget> out = new ArrayList<>();
        for (PlanVersionBundle item : items) {
            ScenarioTarget derived = ScenarioTargets.newScenarioTarget(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateScenarioTarget(ScenarioTarget item) {
        return PlanVersionVariancePolicies.normalizePlanVersionVarianceCode(item.getCode());
    }
}
