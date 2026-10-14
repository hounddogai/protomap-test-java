package com.acme.finance.leasing.renewal.proposal;

public final class RenewalSegments {
    private RenewalSegments() {}

    /** Starts a renewal segment in status created. */
    public static RenewalSegment newRenewalSegment(String code, String title) {
        return new RenewalSegment(code, title, 0.0, false, 0, 0, RenewalSegmentStatus.CREATED);
    }
}
