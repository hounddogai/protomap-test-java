package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.fpna.planversion.versionrollup.PlanVersionAudit;
import com.acme.finance.fpna.planversion.versionrollup.PlanVersionAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanBudgetFromAuditBridge {
    private FallbackHeadcountPlanBudgetFromAuditBridge() {}

    public static Map<String, Double> summarizePlanVersionAuditsForBudget(List<PlanVersionAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanBudget> deriveFallbackHeadcountPlanBudgetsFromAudit(List<PlanVersionAudit> items) {
        List<FallbackHeadcountPlanBudget> out = new ArrayList<>();
        for (PlanVersionAudit item : items) {
            FallbackHeadcountPlanBudget derived = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFallbackHeadcountPlanBudget(FallbackHeadcountPlanBudget item) {
        return PlanVersionAuditPolicies.planVersionAuditBucket(item.adjustedExposure());
    }
}
