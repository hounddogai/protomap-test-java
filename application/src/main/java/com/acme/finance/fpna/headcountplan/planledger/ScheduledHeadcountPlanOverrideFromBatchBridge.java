package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.fpna.headcountplan.batch.AdaptiveHeadcountPlanBatch;
import com.acme.finance.fpna.headcountplan.batch.AdaptiveHeadcountPlanBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledHeadcountPlanOverrideFromBatchBridge {
    private ScheduledHeadcountPlanOverrideFromBatchBridge() {}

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

    public static List<ScheduledHeadcountPlanOverride> deriveScheduledHeadcountPlanOverridesFromBatch(List<AdaptiveHeadcountPlanBatch> items) {
        List<ScheduledHeadcountPlanOverride> out = new ArrayList<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            ScheduledHeadcountPlanOverride derived = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitScheduledHeadcountPlanOverride(ScheduledHeadcountPlanOverride item) {
        return AdaptiveHeadcountPlanBatchPolicies.normalizeAdaptiveHeadcountPlanBatchCode(item.getCode());
    }
}
