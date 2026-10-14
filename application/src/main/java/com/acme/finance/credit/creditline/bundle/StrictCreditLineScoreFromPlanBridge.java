package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.credit.rating.budget.PrimaryRatingPlan;
import com.acme.finance.credit.rating.budget.RatingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictCreditLineScoreFromPlanBridge {
    private StrictCreditLineScoreFromPlanBridge() {}

    public static Map<String, Double> summarizePrimaryRatingPlansForScore(List<PrimaryRatingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryRatingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictCreditLineScore> deriveStrictCreditLineScoresFromPlan(List<PrimaryRatingPlan> items) {
        List<StrictCreditLineScore> out = new ArrayList<>();
        for (PrimaryRatingPlan item : items) {
            StrictCreditLineScore derived = StrictCreditLineScores.newStrictCreditLineScore(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateStrictCreditLineScore(StrictCreditLineScore item) {
        return RatingMilestonePolicies.ratingMilestoneBucket(item.measuredValue());
    }
}
