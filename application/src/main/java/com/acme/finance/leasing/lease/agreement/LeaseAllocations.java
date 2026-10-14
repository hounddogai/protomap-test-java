package com.acme.finance.leasing.lease.agreement;

public final class LeaseAllocations {
    private LeaseAllocations() {}

    /** Starts a lease allocation in status proposed. */
    public static LeaseAllocation newLeaseAllocation(String code, String label) {
        return new LeaseAllocation(code, label, "", "", 0.0, 0, LeaseAllocationStatus.PROPOSED);
    }
}
