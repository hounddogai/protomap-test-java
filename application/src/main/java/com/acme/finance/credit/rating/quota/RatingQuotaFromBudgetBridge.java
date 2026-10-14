package com.acme.finance.credit.rating.quota;

import com.acme.finance.credit.rating.budget.PrimaryRatingPlanPolicies;
import com.acme.finance.credit.rating.budget.RatingBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingQuotaFromBudgetBridge {
    private RatingQuotaFromBudgetBridge() {}

    public static Map<String, Double> summarizeRatingBudgetsForQuota(List<RatingBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RatingQuota> deriveRatingQuotasFromBudget(List<RatingBudget> items) {
        List<RatingQuota> out = new ArrayList<>();
        for (RatingBudget item : items) {
            RatingQuota derived = RatingQuotas.newRatingQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignRatingQuota(RatingQuota item) {
        return PrimaryRatingPlanPolicies.primaryRatingPlanWeight(3, true);
    }
}
