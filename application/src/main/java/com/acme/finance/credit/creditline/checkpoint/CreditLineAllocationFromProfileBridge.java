package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.credit.rating.entry.PendingRatingProfile;
import com.acme.finance.credit.rating.entry.RatingSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineAllocationFromProfileBridge {
    private CreditLineAllocationFromProfileBridge() {}

    public static Map<String, Double> summarizePendingRatingProfilesForAllocation(List<PendingRatingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRatingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineAllocation> deriveCreditLineAllocationsFromProfile(List<PendingRatingProfile> items) {
        List<CreditLineAllocation> out = new ArrayList<>();
        for (PendingRatingProfile item : items) {
            CreditLineAllocation derived = CreditLineAllocations.newCreditLineAllocation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCreditLineAllocation(CreditLineAllocation item) {
        return RatingSegmentPolicies.normalizeRatingSegmentCode(item.getCode());
    }
}
