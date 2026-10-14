package com.acme.finance.cashmgmt.pool.allocation;

public final class PoolAllocations {
    private PoolAllocations() {}

    /** Starts a pool allocation in status proposed. */
    public static PoolAllocation newPoolAllocation(String code, String title) {
        return new PoolAllocation(code, title, "", 0, 0, PoolAllocationStatus.PROPOSED);
    }
}
