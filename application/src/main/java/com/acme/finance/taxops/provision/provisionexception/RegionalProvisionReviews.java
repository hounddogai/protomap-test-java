package com.acme.finance.taxops.provision.provisionexception;

public final class RegionalProvisionReviews {
    private RegionalProvisionReviews() {}

    /** Starts a regional provision review in status draft. */
    public static RegionalProvisionReview newRegionalProvisionReview(String code, String label) {
        return new RegionalProvisionReview(code, label, "", 0, "", "", RegionalProvisionReviewStatus.DRAFT);
    }
}
