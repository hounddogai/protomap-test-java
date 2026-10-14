package com.acme.finance.fpna.allocation.window;

import com.acme.finance.fpna.headcountplan.claim.FallbackHeadcountPlanSummaryPolicies;
import com.acme.finance.fpna.headcountplan.claim.HeadcountPlanQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedAllocationSnapshotFromQuotaBridge {
    private BatchedAllocationSnapshotFromQuotaBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanQuotasForSnapshot(List<HeadcountPlanQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedAllocationSnapshot> deriveBatchedAllocationSnapshotsFromQuota(List<HeadcountPlanQuota> items) {
        List<BatchedAllocationSnapshot> out = new ArrayList<>();
        for (HeadcountPlanQuota item : items) {
            BatchedAllocationSnapshot derived = BatchedAllocationSnapshots.newBatchedAllocationSnapshot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBatchedAllocationSnapshot(BatchedAllocationSnapshot item) {
        return FallbackHeadcountPlanSummaryPolicies.normalizeFallbackHeadcountPlanSummaryCode(item.getCode());
    }
}
