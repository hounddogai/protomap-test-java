package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.credit.rating.target.CappedRatingPlan;
import com.acme.finance.credit.rating.target.RatingRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingAdjustmentFromPlanBridge {
    private RatingAdjustmentFromPlanBridge() {}

    public static Map<String, Double> summarizeCappedRatingPlansForAdjustment(List<CappedRatingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRatingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RatingAdjustment> deriveRatingAdjustmentsFromPlan(List<CappedRatingPlan> items) {
        List<RatingAdjustment> out = new ArrayList<>();
        for (CappedRatingPlan item : items) {
            RatingAdjustment derived = RatingAdjustments.newRatingAdjustment(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitRatingAdjustment(RatingAdjustment item) {
        return RatingRecordPolicies.ratingRecordWeight(5, true);
    }
}
