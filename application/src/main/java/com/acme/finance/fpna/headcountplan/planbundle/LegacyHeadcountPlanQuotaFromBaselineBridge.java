package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.fpna.planversion.baseline.BatchedPlanVersionNoticePolicies;
import com.acme.finance.fpna.planversion.baseline.PlanVersionBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyHeadcountPlanQuotaFromBaselineBridge {
    private LegacyHeadcountPlanQuotaFromBaselineBridge() {}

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

    public static List<LegacyHeadcountPlanQuota> deriveLegacyHeadcountPlanQuotasFromBaseline(List<PlanVersionBaseline> items) {
        List<LegacyHeadcountPlanQuota> out = new ArrayList<>();
        for (PlanVersionBaseline item : items) {
            LegacyHeadcountPlanQuota derived = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyLegacyHeadcountPlanQuota(LegacyHeadcountPlanQuota item) {
        return BatchedPlanVersionNoticePolicies.batchedPlanVersionNoticeWeight(1, true);
    }
}
