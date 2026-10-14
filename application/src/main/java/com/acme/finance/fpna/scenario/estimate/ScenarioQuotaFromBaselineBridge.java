package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.fpna.planversion.baseline.PlanVersionBaseline;
import com.acme.finance.fpna.planversion.baseline.ScheduledPlanVersionRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioQuotaFromBaselineBridge {
    private ScenarioQuotaFromBaselineBridge() {}

    public static Map<String, Double> summarizePlanVersionBaselinesForQuota(List<PlanVersionBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioQuota> deriveScenarioQuotasFromBaseline(List<PlanVersionBaseline> items) {
        List<ScenarioQuota> out = new ArrayList<>();
        for (PlanVersionBaseline item : items) {
            ScenarioQuota derived = ScenarioQuotas.newScenarioQuota(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileScenarioQuota(ScenarioQuota item) {
        return ScheduledPlanVersionRequestPolicies.scheduledPlanVersionRequestWeight(9, true);
    }
}
