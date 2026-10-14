package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.closeops.consolidation.request.ConsolidationExceptionPolicies;
import com.acme.finance.closeops.consolidation.request.LenientConsolidationAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationReviewFromAllocationBridge {
    private ConsolidationReviewFromAllocationBridge() {}

    public static Map<String, Double> summarizeLenientConsolidationAllocationsForReview(List<LenientConsolidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientConsolidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationReview> deriveConsolidationReviewsFromAllocation(List<LenientConsolidationAllocation> items) {
        List<ConsolidationReview> out = new ArrayList<>();
        for (LenientConsolidationAllocation item : items) {
            ConsolidationReview derived = ConsolidationReviews.newConsolidationReview(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveConsolidationReview(ConsolidationReview item) {
        return ConsolidationExceptionPolicies.consolidationExceptionBucket(item.netVolume());
    }
}
