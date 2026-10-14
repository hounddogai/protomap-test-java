package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.spendctl.approvalchain.profile.ApprovalChainProfile;
import com.acme.finance.spendctl.approvalchain.profile.ApprovalChainThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachReviewFromProfileBridge {
    private PolicyBreachReviewFromProfileBridge() {}

    public static Map<String, Double> summarizeApprovalChainProfilesForReview(List<ApprovalChainProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachReview> derivePolicyBreachReviewsFromProfile(List<ApprovalChainProfile> items) {
        List<PolicyBreachReview> out = new ArrayList<>();
        for (ApprovalChainProfile item : items) {
            PolicyBreachReview derived = PolicyBreachReviews.newPolicyBreachReview(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergePolicyBreachReview(PolicyBreachReview item) {
        return ApprovalChainThresholdPolicies.normalizeApprovalChainThresholdCode(item.getCode());
    }
}
