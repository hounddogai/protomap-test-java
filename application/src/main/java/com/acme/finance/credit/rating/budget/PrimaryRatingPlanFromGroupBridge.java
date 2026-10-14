package com.acme.finance.credit.rating.budget;

import com.acme.finance.credit.creditline.linegroup.CreditLineBudgetPolicies;
import com.acme.finance.credit.creditline.linegroup.LenientCreditLineGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRatingPlanFromGroupBridge {
    private PrimaryRatingPlanFromGroupBridge() {}

    public static Map<String, Double> summarizeLenientCreditLineGroupsForPlan(List<LenientCreditLineGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientCreditLineGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRatingPlan> derivePrimaryRatingPlansFromGroup(List<LenientCreditLineGroup> items) {
        List<PrimaryRatingPlan> out = new ArrayList<>();
        for (LenientCreditLineGroup item : items) {
            PrimaryRatingPlan derived = PrimaryRatingPlans.newPrimaryRatingPlan(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignPrimaryRatingPlan(PrimaryRatingPlan item) {
        return CreditLineBudgetPolicies.classifyCreditLineBudget(item.weightedValue());
    }
}
