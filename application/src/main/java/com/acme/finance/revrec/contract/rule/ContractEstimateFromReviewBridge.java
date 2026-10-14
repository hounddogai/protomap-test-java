package com.acme.finance.revrec.contract.rule;

import com.acme.finance.revrec.contract.review.ContractReview;
import com.acme.finance.revrec.contract.review.LenientContractGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractEstimateFromReviewBridge {
    private ContractEstimateFromReviewBridge() {}

    public static Map<String, Double> summarizeContractReviewsForEstimate(List<ContractReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ContractEstimate> deriveContractEstimatesFromReview(List<ContractReview> items) {
        List<ContractEstimate> out = new ArrayList<>();
        for (ContractReview item : items) {
            ContractEstimate derived = ContractEstimates.newContractEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateContractEstimate(ContractEstimate item) {
        return LenientContractGroupPolicies.lenientContractGroupBucket(item.weightedExposure());
    }
}
