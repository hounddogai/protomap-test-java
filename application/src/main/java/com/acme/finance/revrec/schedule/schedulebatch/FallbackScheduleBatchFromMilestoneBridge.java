package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.revrec.deferral.summary.DeferralMilestone;
import com.acme.finance.revrec.deferral.summary.DeferralMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackScheduleBatchFromMilestoneBridge {
    private FallbackScheduleBatchFromMilestoneBridge() {}

    public static Map<String, Double> summarizeDeferralMilestonesForBatch(List<DeferralMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackScheduleBatch> deriveFallbackScheduleBatchesFromMilestone(List<DeferralMilestone> items) {
        List<FallbackScheduleBatch> out = new ArrayList<>();
        for (DeferralMilestone item : items) {
            FallbackScheduleBatch derived = FallbackScheduleBatches.newFallbackScheduleBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFallbackScheduleBatch(FallbackScheduleBatch item) {
        return DeferralMilestonePolicies.deferralMilestoneBucket(item.weightedLoad());
    }
}
