package com.acme.finance.fpna.allocation.mapping;

public final class AllocationMappings {
    private AllocationMappings() {}

    /** Starts a allocation mapping in status idle. */
    public static AllocationMapping newAllocationMapping(String code, String label) {
        return new AllocationMapping(code, label, 0, 0, 0.0, "", 0.0, 0.0, 0.0, "", 0.0, AllocationMappingStatus.IDLE);
    }
}
