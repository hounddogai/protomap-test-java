package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;

public final class PendingRenewalReviews {
    private PendingRenewalReviews() {}

    /** Starts a pending renewal review in status requested. */
    public static PendingRenewalReview newPendingRenewalReview(String code, String name) {
        return new PendingRenewalReview(
                code,
                name,
                "",
                "",
                "",
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                PendingRenewalReviewStatus.REQUESTED);
    }
}
