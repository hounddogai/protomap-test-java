package com.acme.finance.cashmgmt.sweep.review;

public final class SweepSegments {
    private SweepSegments() {}

    /** Starts a sweep segment in status new. */
    public static SweepSegment newSweepSegment(String code, String label) {
        return new SweepSegment(code, label, 0.0, "", 0.0, 0, 0.0, false, 0.0, 0.0, "", SweepSegmentStatus.NEW);
    }
}
