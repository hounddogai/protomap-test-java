package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.spendctl.approvalchain.variance.ApprovalChainTarget;
import com.acme.finance.spendctl.approvalchain.variance.ApprovalChainTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitReviewFromTargetBridge {
    private SpendLimitReviewFromTargetBridge() {}

    public static Map<String, Double> summarizeApprovalChainTargetsForReview(List<ApprovalChainTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitReview> deriveSpendLimitReviewsFromTarget(List<ApprovalChainTarget> items) {
        List<SpendLimitReview> out = new ArrayList<>();
        for (ApprovalChainTarget item : items) {
            SpendLimitReview derived = SpendLimitReviews.newSpendLimitReview(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectSpendLimitReview(SpendLimitReview item) {
        return ApprovalChainTargetPolicies.normalizeApprovalChainTargetCode(item.getCode());
    }
}
