package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.HashMap;

public final class NavReviews {
    private NavReviews() {}

    /** Starts a nav review in status draft. */
    public static NavReview newNavReview(String code, String name) {
        return new NavReview(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0,
                new HashMap<>(),
                "",
                "",
                0.0,
                NavReviewStatus.DRAFT);
    }
}
