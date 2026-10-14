package com.acme.finance.fpna.allocation.allocationoverride;

public final class AllocationExceptions {
    private AllocationExceptions() {}

    /** Starts a allocation exception in status open. */
    public static AllocationException newAllocationException(String code, String name) {
        return new AllocationException(code, name, 0, false, 0, "", 0, 0.0, 0, AllocationExceptionStatus.OPEN);
    }
}
