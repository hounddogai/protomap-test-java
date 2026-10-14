package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.investor.distribution.review.DistributionLedgerPolicies;
import com.acme.finance.investor.distribution.review.StrictDistributionReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedAllocationItemFromReviewBridge {
    private WeightedAllocationItemFromReviewBridge() {}

    public static Map<String, Double> summarizeStrictDistributionReviewsForItem(List<StrictDistributionReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDistributionReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedAllocationItem> deriveWeightedAllocationItemsFromReview(List<StrictDistributionReview> items) {
        List<WeightedAllocationItem> out = new ArrayList<>();
        for (StrictDistributionReview item : items) {
            WeightedAllocationItem derived = WeightedAllocationItems.newWeightedAllocationItem(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectWeightedAllocationItem(WeightedAllocationItem item) {
        return DistributionLedgerPolicies.distributionLedgerWeight(5, true);
    }
}
