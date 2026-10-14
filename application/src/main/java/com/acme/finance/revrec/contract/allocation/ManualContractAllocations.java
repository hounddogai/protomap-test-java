package com.acme.finance.revrec.contract.allocation;

public final class ManualContractAllocations {
    private ManualContractAllocations() {}

    /** Starts a manual contract allocation in status proposed. */
    public static ManualContractAllocation newManualContractAllocation(String code, String title) {
        return new ManualContractAllocation(code, title, 0, "", 0, "", 0.0, ManualContractAllocationStatus.PROPOSED);
    }
}
