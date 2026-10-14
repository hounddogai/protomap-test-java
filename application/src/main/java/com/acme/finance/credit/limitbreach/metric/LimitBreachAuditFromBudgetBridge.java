package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.credit.rating.budget.BatchedRatingBudget;
import com.acme.finance.credit.rating.budget.RatingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachAuditFromBudgetBridge {
    private LimitBreachAuditFromBudgetBridge() {}

    public static Map<String, Double> summarizeBatchedRatingBudgetsForAudit(List<BatchedRatingBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRatingBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachAudit> deriveLimitBreachAuditsFromBudget(List<BatchedRatingBudget> items) {
        List<LimitBreachAudit> out = new ArrayList<>();
        for (BatchedRatingBudget item : items) {
            LimitBreachAudit derived = LimitBreachAudits.newLimitBreachAudit(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateLimitBreachAudit(LimitBreachAudit item) {
        return RatingMilestonePolicies.ratingMilestoneWeight(5, true);
    }
}
