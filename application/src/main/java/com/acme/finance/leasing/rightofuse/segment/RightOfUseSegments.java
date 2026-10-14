package com.acme.finance.leasing.rightofuse.segment;

public final class RightOfUseSegments {
    private RightOfUseSegments() {}

    /** Starts a right of use segment in status planned. */
    public static RightOfUseSegment newRightOfUseSegment(String code, String label) {
        return new RightOfUseSegment(code, label, 0, 0, 0.0, 0.0, 0.0, "", 0, RightOfUseSegmentStatus.PLANNED);
    }
}
