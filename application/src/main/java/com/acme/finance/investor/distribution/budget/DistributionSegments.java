package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;

public final class DistributionSegments {
    private DistributionSegments() {}

    /** Starts a distribution segment in status requested. */
    public static DistributionSegment newDistributionSegment(String code, String title) {
        return new DistributionSegment(code, title, new ArrayList<>(), 0, 0.0, "", DistributionSegmentStatus.REQUESTED);
    }
}
