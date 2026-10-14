package com.acme.finance.fpna.allocation.estimate;

public final class AllocationSegments {
    private AllocationSegments() {}

    /** Starts a allocation segment in status requested. */
    public static AllocationSegment newAllocationSegment(String code, String name) {
        return new AllocationSegment(code, name, "", false, 0, "", "", 0, "", AllocationSegmentStatus.REQUESTED);
    }
}
