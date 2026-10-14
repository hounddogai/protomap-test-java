package com.acme.finance.taxops.provision.allocation;

public final class ProvisionAllocations {
    private ProvisionAllocations() {}

    /** Starts a provision allocation in status idle. */
    public static ProvisionAllocation newProvisionAllocation(String code, String title) {
        return new ProvisionAllocation(code, title, "", "", 0.0, 0, 0, ProvisionAllocationStatus.IDLE);
    }
}
