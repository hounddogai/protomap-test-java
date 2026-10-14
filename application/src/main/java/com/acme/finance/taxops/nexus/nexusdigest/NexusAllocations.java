package com.acme.finance.taxops.nexus.nexusdigest;

public final class NexusAllocations {
    private NexusAllocations() {}

    /** Starts a nexus allocation in status proposed. */
    public static NexusAllocation newNexusAllocation(String code, String name) {
        return new NexusAllocation(code, name, 0, 0.0, "", NexusAllocationStatus.PROPOSED);
    }
}
