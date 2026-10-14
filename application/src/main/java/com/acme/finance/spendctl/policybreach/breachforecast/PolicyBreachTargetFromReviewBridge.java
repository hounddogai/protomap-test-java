package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.spendctl.purchasecard.review.PurchaseCardMilestonePolicies;
import com.acme.finance.spendctl.purchasecard.review.SeasonalPurchaseCardReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachTargetFromReviewBridge {
    private PolicyBreachTargetFromReviewBridge() {}

    public static Map<String, Double> summarizeSeasonalPurchaseCardReviewsForTarget(List<SeasonalPurchaseCardReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalPurchaseCardReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachTarget> derivePolicyBreachTargetsFromReview(List<SeasonalPurchaseCardReview> items) {
        List<PolicyBreachTarget> out = new ArrayList<>();
        for (SeasonalPurchaseCardReview item : items) {
            PolicyBreachTarget derived = PolicyBreachTargets.newPolicyBreachTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolvePolicyBreachTarget(PolicyBreachTarget item) {
        return PurchaseCardMilestonePolicies.purchaseCardMilestoneWeight(7, true);
    }
}
