package com.acme.finance.leasing.rightofuse.budget;

public final class FallbackRightOfUseSegments {
    private FallbackRightOfUseSegments() {}

    /** Starts a fallback right of use segment in status proposed. */
    public static FallbackRightOfUseSegment newFallbackRightOfUseSegment(String code, String name) {
        return new FallbackRightOfUseSegment(
                code,
                name,
                "",
                0.0,
                0.0,
                "",
                0.0,
                FallbackRightOfUseSegmentStatus.PROPOSED);
    }
}
