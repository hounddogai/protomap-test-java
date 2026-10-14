package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanBatchPolicies;
import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveHeadcountPlanBatchFromOverrideBridge {
    private AdaptiveHeadcountPlanBatchFromOverrideBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanOverridesForBatch(List<HeadcountPlanOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveHeadcountPlanBatch> deriveAdaptiveHeadcountPlanBatchesFromOverride(List<HeadcountPlanOverride> items) {
        List<AdaptiveHeadcountPlanBatch> out = new ArrayList<>();
        for (HeadcountPlanOverride item : items) {
            AdaptiveHeadcountPlanBatch derived = AdaptiveHeadcountPlanBatches.newAdaptiveHeadcountPlanBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAdaptiveHeadcountPlanBatch(AdaptiveHeadcountPlanBatch item) {
        return HeadcountPlanBatchPolicies.headcountPlanBatchBucket(item.adjustedLoad());
    }
}
