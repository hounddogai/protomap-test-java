package com.acme.finance.closeops.periodclose.digest;

public final class PeriodCloseSegments {
    private PeriodCloseSegments() {}

    /** Starts a period close segment in status open. */
    public static PeriodCloseSegment newPeriodCloseSegment(String code, String title) {
        return new PeriodCloseSegment(code, title, "", "", "", "", 0, PeriodCloseSegmentStatus.OPEN);
    }
}
