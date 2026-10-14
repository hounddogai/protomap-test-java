package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.closeops.elimination.variance.BatchedEliminationClaim;
import com.acme.finance.closeops.elimination.variance.PendingEliminationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationReviewFromClaimBridge {
    private ReconciliationReviewFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedEliminationClaimsForReview(List<BatchedEliminationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedEliminationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationReview> deriveReconciliationReviewsFromClaim(List<BatchedEliminationClaim> items) {
        List<ReconciliationReview> out = new ArrayList<>();
        for (BatchedEliminationClaim item : items) {
            ReconciliationReview derived = ReconciliationReviews.newReconciliationReview(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeReconciliationReview(ReconciliationReview item) {
        return PendingEliminationExceptionPolicies.pendingEliminationExceptionBucket(item.measuredValue());
    }
}
