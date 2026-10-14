package com.acme.finance.investor.nav.threshold;

public final class NavSegments {
    private NavSegments() {}

    /** Starts a nav segment in status idle. */
    public static NavSegment newNavSegment(String code, String title) {
        return new NavSegment(code, title, 0, 0, 0.0, "", 0, false, "", 0, "", NavSegmentStatus.IDLE);
    }
}
