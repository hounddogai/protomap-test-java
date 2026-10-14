package com.acme.finance.fpna.driver.agreement;

import java.util.HashMap;

public final class DriverReviews {
    private DriverReviews() {}

    /** Starts a driver review in status idle. */
    public static DriverReview newDriverReview(String code, String name) {
        return new DriverReview(code, name, 0, 0.0, "", 0.0, 0.0, new HashMap<>(), "", "", "", DriverReviewStatus.IDLE);
    }
}
