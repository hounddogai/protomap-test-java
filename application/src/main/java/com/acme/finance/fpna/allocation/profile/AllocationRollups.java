package com.acme.finance.fpna.allocation.profile;

public final class AllocationRollups {
    private AllocationRollups() {}

    /** Starts a allocation rollup in status requested. */
    public static AllocationRollup newAllocationRollup(String code, String name) {
        return new AllocationRollup(code, name, 0.0, "", "", 0, 0.0, AllocationRollupStatus.REQUESTED);
    }
}
