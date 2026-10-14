package com.acme.finance.spendctl.policybreach.review;

public final class SeasonalPolicyBreachReviews {
    private SeasonalPolicyBreachReviews() {}

    /** Starts a seasonal policy breach review in status new. */
    public static SeasonalPolicyBreachReview newSeasonalPolicyBreachReview(String code, String title) {
        return new SeasonalPolicyBreachReview(code, title, "", "", 0, SeasonalPolicyBreachReviewStatus.NEW);
    }
}
