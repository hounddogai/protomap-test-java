package com.acme.finance.cashmgmt.sweep.segment;

public final class RegionalSweepSegments {
    private RegionalSweepSegments() {}

    /** Starts a regional sweep segment in status planned. */
    public static RegionalSweepSegment newRegionalSweepSegment(String code, String name) {
        return new RegionalSweepSegment(code, name, 0, 0, "", 0.0, "", 0.0, RegionalSweepSegmentStatus.PLANNED);
    }
}
