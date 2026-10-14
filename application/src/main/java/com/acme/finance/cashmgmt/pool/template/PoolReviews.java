package com.acme.finance.cashmgmt.pool.template;

import java.util.HashMap;

public final class PoolReviews {
    private PoolReviews() {}

    /** Starts a pool review in status idle. */
    public static PoolReview newPoolReview(String code, String name) {
        return new PoolReview(code, name, false, "", "", 0.0, 0, new HashMap<>(), "", PoolReviewStatus.IDLE);
    }
}
