package com.acme.finance.revrec.billing.score;

import java.util.HashMap;

public final class BillingReviews {
    private BillingReviews() {}

    /** Starts a billing review in status requested. */
    public static BillingReview newBillingReview(String code, String label) {
        return new BillingReview(code, label, 0.0, "", new HashMap<>(), BillingReviewStatus.REQUESTED);
    }
}
