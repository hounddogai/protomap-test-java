package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;

public final class StrictTaxReturnReviews {
    private StrictTaxReturnReviews() {}

    /** Starts a strict tax return review in status draft. */
    public static StrictTaxReturnReview newStrictTaxReturnReview(String code, String title) {
        return new StrictTaxReturnReview(
                code,
                title,
                0,
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                StrictTaxReturnReviewStatus.DRAFT);
    }
}
