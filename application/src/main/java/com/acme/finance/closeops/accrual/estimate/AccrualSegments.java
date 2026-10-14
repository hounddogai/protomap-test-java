package com.acme.finance.closeops.accrual.estimate;

public final class AccrualSegments {
    private AccrualSegments() {}

    /** Starts a accrual segment in status created. */
    public static AccrualSegment newAccrualSegment(String code, String name) {
        return new AccrualSegment(code, name, "", 0, 0, 0, 0.0, "", "", "", AccrualSegmentStatus.CREATED);
    }
}
