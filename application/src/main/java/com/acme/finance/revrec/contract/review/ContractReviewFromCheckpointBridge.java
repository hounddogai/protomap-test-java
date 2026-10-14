package com.acme.finance.revrec.contract.review;

import com.acme.finance.revrec.billing.window.BatchedBillingCheckpoint;
import com.acme.finance.revrec.billing.window.BillingWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractReviewFromCheckpointBridge {
    private ContractReviewFromCheckpointBridge() {}

    public static Map<String, Double> summarizeBatchedBillingCheckpointsForReview(List<BatchedBillingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedBillingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ContractReview> deriveContractReviewsFromCheckpoint(List<BatchedBillingCheckpoint> items) {
        List<ContractReview> out = new ArrayList<>();
        for (BatchedBillingCheckpoint item : items) {
            ContractReview derived = ContractReviews.newContractReview(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyContractReview(ContractReview item) {
        return BillingWindowPolicies.billingWindowBucket(item.projectedTotal());
    }
}
