package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.fpna.planversion.versionallocation.FallbackPlanVersionAllocationPolicies;
import com.acme.finance.fpna.planversion.versionallocation.TieredPlanVersionNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPlanVersionThresholdFromNoticeBridge {
    private BatchedPlanVersionThresholdFromNoticeBridge() {}

    public static Map<String, Double> summarizeTieredPlanVersionNoticesForThreshold(List<TieredPlanVersionNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPlanVersionNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPlanVersionThreshold> deriveBatchedPlanVersionThresholdsFromNotice(List<TieredPlanVersionNotice> items) {
        List<BatchedPlanVersionThreshold> out = new ArrayList<>();
        for (TieredPlanVersionNotice item : items) {
            BatchedPlanVersionThreshold derived = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateBatchedPlanVersionThreshold(BatchedPlanVersionThreshold item) {
        return FallbackPlanVersionAllocationPolicies.fallbackPlanVersionAllocationWeight(1, true);
    }
}
