package com.acme.finance.revrec.billing.score;

import com.acme.finance.revrec.schedule.item.TieredScheduleMilestone;
import com.acme.finance.revrec.schedule.item.TieredScheduleMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingReviewFromMilestoneBridge {
    private BillingReviewFromMilestoneBridge() {}

    public static Map<String, Double> summarizeTieredScheduleMilestonesForReview(List<TieredScheduleMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredScheduleMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BillingReview> deriveBillingReviewsFromMilestone(List<TieredScheduleMilestone> items) {
        List<BillingReview> out = new ArrayList<>();
        for (TieredScheduleMilestone item : items) {
            BillingReview derived = BillingReviews.newBillingReview(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitBillingReview(BillingReview item) {
        return TieredScheduleMilestonePolicies.classifyTieredScheduleMilestone(item.measuredValue());
    }
}
