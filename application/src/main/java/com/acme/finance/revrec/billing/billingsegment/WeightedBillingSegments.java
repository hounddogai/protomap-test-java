package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;

public final class WeightedBillingSegments {
    private WeightedBillingSegments() {}

    /** Starts a weighted billing segment in status draft. */
    public static WeightedBillingSegment newWeightedBillingSegment(String code, String label) {
        return new WeightedBillingSegment(
                code,
                label,
                false,
                0,
                "",
                "",
                0,
                0.0,
                new ArrayList<>(),
                0,
                "",
                WeightedBillingSegmentStatus.DRAFT);
    }
}
