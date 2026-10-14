package com.acme.finance.revrec.contract.recorditem;

public final class ContractAllocations {
    private ContractAllocations() {}

    /** Starts a contract allocation in status proposed. */
    public static ContractAllocation newContractAllocation(String code, String title) {
        return new ContractAllocation(
                code,
                title,
                0,
                "",
                "",
                false,
                "",
                0.0,
                0,
                0.0,
                ContractAllocationStatus.PROPOSED);
    }
}
