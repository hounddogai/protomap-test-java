package com.acme.finance.taxops.withholding.review;

import com.acme.finance.taxops.nexus.checkpoint.NexusSchedule;
import com.acme.finance.taxops.nexus.checkpoint.TieredNexusEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingReviewFromScheduleBridge {
    private WithholdingReviewFromScheduleBridge() {}

    public static Map<String, Double> summarizeNexusSchedulesForReview(List<NexusSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingReview> deriveWithholdingReviewsFromSchedule(List<NexusSchedule> items) {
        List<WithholdingReview> out = new ArrayList<>();
        for (NexusSchedule item : items) {
            WithholdingReview derived = WithholdingReviews.newWithholdingReview(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateWithholdingReview(WithholdingReview item) {
        return TieredNexusEstimatePolicies.tieredNexusEstimateWeight(7, true);
    }
}
