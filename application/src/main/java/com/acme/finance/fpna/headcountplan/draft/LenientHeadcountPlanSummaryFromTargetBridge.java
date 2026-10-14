package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.fpna.variance.variancethreshold.DefaultVarianceTarget;
import com.acme.finance.fpna.variance.variancethreshold.DefaultVarianceTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientHeadcountPlanSummaryFromTargetBridge {
    private LenientHeadcountPlanSummaryFromTargetBridge() {}

    public static Map<String, Double> summarizeDefaultVarianceTargetsForSummary(List<DefaultVarianceTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultVarianceTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientHeadcountPlanSummary> deriveLenientHeadcountPlanSummariesFromTarget(List<DefaultVarianceTarget> items) {
        List<LenientHeadcountPlanSummary> out = new ArrayList<>();
        for (DefaultVarianceTarget item : items) {
            LenientHeadcountPlanSummary derived = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeLenientHeadcountPlanSummary(LenientHeadcountPlanSummary item) {
        return DefaultVarianceTargetPolicies.classifyDefaultVarianceTarget(item.weightedLoad());
    }
}
