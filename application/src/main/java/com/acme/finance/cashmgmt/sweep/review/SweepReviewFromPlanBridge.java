package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.cashmgmt.cashposition.checkpoint.CashPositionPlan;
import com.acme.finance.cashmgmt.cashposition.checkpoint.ScheduledCashPositionCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepReviewFromPlanBridge {
    private SweepReviewFromPlanBridge() {}

    public static Map<String, Double> summarizeCashPositionPlansForReview(List<CashPositionPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SweepReview> deriveSweepReviewsFromPlan(List<CashPositionPlan> items) {
        List<SweepReview> out = new ArrayList<>();
        for (CashPositionPlan item : items) {
            SweepReview derived = SweepReviews.newSweepReview(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceSweepReview(SweepReview item) {
        return ScheduledCashPositionCheckpointPolicies.scheduledCashPositionCheckpointWeight(9, true);
    }
}
