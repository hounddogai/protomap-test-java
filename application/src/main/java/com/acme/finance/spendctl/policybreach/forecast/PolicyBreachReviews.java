package com.acme.finance.spendctl.policybreach.forecast;

public final class PolicyBreachReviews {
    private PolicyBreachReviews() {}

    /** Starts a policy breach review in status new. */
    public static PolicyBreachReview newPolicyBreachReview(String code, String label) {
        return new PolicyBreachReview(code, label, 0, 0, "", 0.0, 0, 0, PolicyBreachReviewStatus.NEW);
    }
}
