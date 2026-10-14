package com.acme.finance.fpna.allocation.mapping;

public final class RegionalAllocationSegments {
    private RegionalAllocationSegments() {}

    /** Starts a regional allocation segment in status planned. */
    public static RegionalAllocationSegment newRegionalAllocationSegment(String code, String title) {
        return new RegionalAllocationSegment(code, title, "", "", "", "", 0.0, RegionalAllocationSegmentStatus.PLANNED);
    }
}
