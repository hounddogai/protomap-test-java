package com.acme.finance.fpna.allocation.preference;

public final class AllocationGroups {
    private AllocationGroups() {}

    /** Starts a allocation group in status planned. */
    public static AllocationGroup newAllocationGroup(String code, String title) {
        return new AllocationGroup(code, title, false, 0.0, "", 0, false, 0, AllocationGroupStatus.PLANNED);
    }
}
