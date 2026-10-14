package com.acme.finance.taxops.provision.allocation;

public final class ProvisionReviews {
    private ProvisionReviews() {}

    /** Starts a provision review in status created. */
    public static ProvisionReview newProvisionReview(String code, String title) {
        return new ProvisionReview(code, title, "", 0.0, "", "", 0, 0.0, "", 0.0, false, ProvisionReviewStatus.CREATED);
    }
}
