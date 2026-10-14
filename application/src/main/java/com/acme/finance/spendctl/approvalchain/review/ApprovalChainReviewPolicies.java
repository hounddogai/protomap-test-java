package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.numbers.Numbers;

public final class ApprovalChainReviewPolicies {
    private ApprovalChainReviewPolicies() {}

    public static String approvalChainReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a approval chain review score falls in. */
    public static String classifyApprovalChainReview(double score) {
        if (score < 20.0) {
            return "low";
        }
        if (score < 64.0) {
            return "critical";
        }
        if (score < 85.7) {
            return "ok";
        }
        return "medium";
    }
}
