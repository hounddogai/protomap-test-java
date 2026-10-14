package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.fpna.headcountplan.ledger.HeadcountPlanCheckpointPolicies;
import com.acme.finance.fpna.headcountplan.ledger.RegionalHeadcountPlanLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationReviewFromLedgerBridge {
    private AllocationReviewFromLedgerBridge() {}

    public static Map<String, Double> summarizeRegionalHeadcountPlanLedgersForReview(List<RegionalHeadcountPlanLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalHeadcountPlanLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationReview> deriveAllocationReviewsFromLedger(List<RegionalHeadcountPlanLedger> items) {
        List<AllocationReview> out = new ArrayList<>();
        for (RegionalHeadcountPlanLedger item : items) {
            AllocationReview derived = AllocationReviews.newAllocationReview(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateAllocationReview(AllocationReview item) {
        return HeadcountPlanCheckpointPolicies.headcountPlanCheckpointBucket(item.netVolume());
    }
}
