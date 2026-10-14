package com.acme.finance.leasing.renewal.summary;

public final class RenewalAllocations {
    private RenewalAllocations() {}

    /** Starts a renewal allocation in status created. */
    public static RenewalAllocation newRenewalAllocation(String code, String title) {
        return new RenewalAllocation(code, title, "", 0, "", "", RenewalAllocationStatus.CREATED);
    }
}
