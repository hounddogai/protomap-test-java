package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;

public final class AllocationSegments {
    private AllocationSegments() {}

    /** Starts a allocation segment in status proposed. */
    public static AllocationSegment newAllocationSegment(String code, String title) {
        return new AllocationSegment(
                code,
                title,
                "",
                "",
                0.0,
                false,
                0.0,
                "",
                "",
                new ArrayList<>(),
                "",
                AllocationSegmentStatus.PROPOSED);
    }
}
