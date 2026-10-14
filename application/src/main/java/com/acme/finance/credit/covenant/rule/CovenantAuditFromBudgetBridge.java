package com.acme.finance.credit.covenant.rule;

import com.acme.finance.credit.exposure.allocation.AdaptiveExposureAllocationPolicies;
import com.acme.finance.credit.exposure.allocation.ExposureBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantAuditFromBudgetBridge {
    private CovenantAuditFromBudgetBridge() {}

    public static Map<String, Double> summarizeExposureBudgetsForAudit(List<ExposureBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantAudit> deriveCovenantAuditsFromBudget(List<ExposureBudget> items) {
        List<CovenantAudit> out = new ArrayList<>();
        for (ExposureBudget item : items) {
            CovenantAudit derived = CovenantAudits.newCovenantAudit(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyCovenantAudit(CovenantAudit item) {
        return AdaptiveExposureAllocationPolicies.adaptiveExposureAllocationBucket(item.weightedTotal());
    }
}
