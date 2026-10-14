package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.leasing.renewal.review.PendingRenewalCheckpoint;
import com.acme.finance.leasing.renewal.review.RenewalReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedRightOfUseDraftFromCheckpointBridge {
    private BatchedRightOfUseDraftFromCheckpointBridge() {}

    public static Map<String, Double> summarizePendingRenewalCheckpointsForDraft(List<PendingRenewalCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRenewalCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedRightOfUseDraft> deriveBatchedRightOfUseDraftsFromCheckpoint(List<PendingRenewalCheckpoint> items) {
        List<BatchedRightOfUseDraft> out = new ArrayList<>();
        for (PendingRenewalCheckpoint item : items) {
            BatchedRightOfUseDraft derived = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceBatchedRightOfUseDraft(BatchedRightOfUseDraft item) {
        return RenewalReviewPolicies.classifyRenewalReview(item.measuredValue());
    }
}
