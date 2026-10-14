package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.spendctl.policybreach.mapping.LenientPolicyBreachTarget;
import com.acme.finance.spendctl.policybreach.mapping.LenientPolicyBreachTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalPolicyBreachReviewFromTargetBridge {
    private SeasonalPolicyBreachReviewFromTargetBridge() {}

    public static Map<String, Double> summarizeLenientPolicyBreachTargetsForReview(List<LenientPolicyBreachTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientPolicyBreachTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalPolicyBreachReview> deriveSeasonalPolicyBreachReviewsFromTarget(List<LenientPolicyBreachTarget> items) {
        List<SeasonalPolicyBreachReview> out = new ArrayList<>();
        for (LenientPolicyBreachTarget item : items) {
            SeasonalPolicyBreachReview derived = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceSeasonalPolicyBreachReview(SeasonalPolicyBreachReview item) {
        return LenientPolicyBreachTargetPolicies.lenientPolicyBreachTargetWeight(9, true);
    }
}
