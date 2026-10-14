package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.credit.rating.window.PrimaryRatingWindowPolicies;
import com.acme.finance.credit.rating.window.RatingPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachQuotaFromPlanBridge {
    private LimitBreachQuotaFromPlanBridge() {}

    public static Map<String, Double> summarizeRatingPlansForQuota(List<RatingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachQuota> deriveLimitBreachQuotasFromPlan(List<RatingPlan> items) {
        List<LimitBreachQuota> out = new ArrayList<>();
        for (RatingPlan item : items) {
            LimitBreachQuota derived = LimitBreachQuotas.newLimitBreachQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankLimitBreachQuota(LimitBreachQuota item) {
        return PrimaryRatingWindowPolicies.classifyPrimaryRatingWindow(item.projectedVolume());
    }
}
