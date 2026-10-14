package com.acme.finance.revrec.billing.segment;

import java.util.HashMap;

public final class BillingSegments {
    private BillingSegments() {}

    /** Starts a billing segment in status new. */
    public static BillingSegment newBillingSegment(String code, String name) {
        return new BillingSegment(code, name, 0, "", new HashMap<>(), 0, 0.0, 0, 0.0, 0, 0.0, BillingSegmentStatus.NEW);
    }
}
