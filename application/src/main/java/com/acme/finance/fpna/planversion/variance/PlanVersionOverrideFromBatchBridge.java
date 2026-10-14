package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.fpna.headcountplan.batch.AdaptiveHeadcountPlanBatch;
import com.acme.finance.fpna.headcountplan.batch.HeadcountPlanEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionOverrideFromBatchBridge {
    private PlanVersionOverrideFromBatchBridge() {}

    public static Map<String, Double> summarizeAdaptiveHeadcountPlanBatchesForOverride(List<AdaptiveHeadcountPlanBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionOverride> derivePlanVersionOverridesFromBatch(List<AdaptiveHeadcountPlanBatch> items) {
        List<PlanVersionOverride> out = new ArrayList<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            PlanVersionOverride derived = PlanVersionOverrides.newPlanVersionOverride(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcilePlanVersionOverride(PlanVersionOverride item) {
        return HeadcountPlanEstimatePolicies.headcountPlanEstimateBucket(item.measuredValue());
    }
}
