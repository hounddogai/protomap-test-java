package com.acme.finance.investor.allocation.claim;

public final class AllocationRollups {
    private AllocationRollups() {}

    /** Starts a allocation rollup in status planned. */
    public static AllocationRollup newAllocationRollup(String code, String name) {
        return new AllocationRollup(code, name, "", 0, 0.0, 0.0, 0, 0.0, "", "", "", AllocationRollupStatus.PLANNED);
    }
}
