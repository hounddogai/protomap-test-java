package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.credit.rating.snapshot.CappedRatingMilestonePolicies;
import com.acme.finance.credit.rating.snapshot.RatingSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachBudgetFromSnapshotBridge {
    private LimitBreachBudgetFromSnapshotBridge() {}

    public static Map<String, Double> summarizeRatingSnapshotsForBudget(List<RatingSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachBudget> deriveLimitBreachBudgetsFromSnapshot(List<RatingSnapshot> items) {
        List<LimitBreachBudget> out = new ArrayList<>();
        for (RatingSnapshot item : items) {
            LimitBreachBudget derived = LimitBreachBudgets.newLimitBreachBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeLimitBreachBudget(LimitBreachBudget item) {
        return CappedRatingMilestonePolicies.normalizeCappedRatingMilestoneCode(item.getCode());
    }
}
